*-----------------------------------------------------------
* Title      : uart.X68 - Lab 9, Question 3
* Written by : Shazaib Aftab
* Date       : 2026/11/24
* Description: Interrupt-driven software UART
*-----------------------------------------------------------

*--- TRAP #15 tasks (see Fig. 2 for task 32) ---------------
TASK_PUTCH  EQU     6               ; display character in D1.B
TASK_PUTSLN EQU     13              ; display string at (A1) + CR,LF
TASK_HW     EQU     32              ; hardware/simulator task
HW_WINDOW   EQU     0               ; show hardware window
HW_LEDADDR  EQU     2               ; return address of LEDs in D1.L
HW_AUTOIRQ  EQU     6               ; set Auto IRQ (D2.B, D3.L)

*--- Transmitter configuration -----------------------------
IRQ_LEVEL   EQU     5               ; baud-rate interrupt level
BIT_MS      EQU     250             ; 250 ms per bit = 4 baud
FRAME_BITS  EQU     10              ; start + 7 data + parity + stop

* Additional constants
HW_EXCEPT   EQU     5               ; enable exception processing
TXVECTOR    EQU     (24+IRQ_LEVEL)*4 ; level-5 autovector: $74

            ORG     $1000
START:

* Show the hardware window and find the LEDs.
            MOVE.L  #TASK_HW,D0
            MOVE.B  #HW_WINDOW,D1
            TRAP    #15

            MOVE.L  #TASK_HW,D0
            MOVE.B  #HW_LEDADDR,D1
            TRAP    #15
            MOVE.L  D1,LEDPTR

* 1: Install TXISR at the level-5 autovector.
* Mask interrupts while setting everything up.

            MOVE.W  #$2700,SR
            MOVE.L  #TXISR,TXVECTOR

* Do not disable all Auto IRQs here.
* That global shutdown call belongs at the end.

* 2: Initialize the transmitter and private ISR state.

            CLR.B   TXBUF
            MOVE.B  #1,TxRDY
            MOVE.B  #1,TxEMT

            CLR.B   BITSLEFT
            CLR.W   SHIFTREG
            CLR.B   CURRENT

* Set the initial idle line and LED history to all ones.

            MOVE.B  #$FF,LEDPAT
            MOVEA.L LEDPTR,A0
            MOVE.B  #$FF,(A0)

* 3: Enable exception processing and accept IRQ 5.

            MOVE.L  #TASK_HW,D0
            MOVE.B  #HW_EXCEPT,D1
            TRAP    #15

            ANDI.W  #$F8FF,SR

* 4: Enable automatic IRQ 5 every 250 milliseconds.

            MOVE.L  #TASK_HW,D0
            MOVE.L  #HW_AUTOIRQ,D1
            MOVE.L  #$85,D2
            MOVE.L  #BIT_MS,D3
            TRAP    #15

* 5: Send MESSAGE one character at a time.

            LEA     MESSAGE,A2

NEXT_CHAR:
            MOVE.B  (A2)+,D4
            BEQ     WAIT_EMPTY

* Wait until the transmit buffer is available.

WAIT_READY:
            TST.B   TxRDY
            BEQ     WAIT_READY

* Critical section: preserve SR and block IRQ 5.

            MOVE.W  SR,-(SP)
            ORI.W   #$0700,SR

* Queue the character before marking the buffer occupied.

            MOVE.B  D4,TXBUF
            CLR.B   TxRDY
            CLR.B   TxEMT

* Restore the previous SR, including its interrupt mask.

            MOVE.W  (SP)+,SR
            BRA     NEXT_CHAR

* 6: The null terminator is not transmitted.
* Wait until the final stop bit has been sent.

WAIT_EMPTY:
            TST.B   TxEMT
            BEQ     WAIT_EMPTY

* Disable all automatic interrupts only after completion.

            MOVE.L  #TASK_HW,D0
            MOVE.L  #HW_AUTOIRQ,D1
            MOVEQ   #0,D2
            TRAP    #15

            SIMHALT
            
*-----------------------------------------------------------
* TXISR - level-5 Auto IRQ handler. Sends exactly one bit.
*
* The frame is stored in SHIFTREG:
*   bit 0    = start bit, always 0
*   bits 1-7 = seven data bits
*   bit 8    = even-parity bit
*   bit 9    = stop bit, always 1
*
* Right shifts send the bits in the required order.
* BITSLEFT = 0 means no frame is currently in progress.
*-----------------------------------------------------------
TXISR:
            MOVEM.L D0-D7/A0-A6,-(SP)

* Continue the current frame if one is in progress.
            TST.B   BITSLEFT
            BNE     SEND_BIT

* No active frame: check for a waiting character.
            TST.B   TxRDY
            BNE     SEND_IDLE

* Copy the character into private ISR storage.
* Retain only the seven data bits.
            MOVEQ   #0,D1
            MOVE.B  TXBUF,D1
            ANDI.W  #$007F,D1
            MOVE.B  D1,CURRENT

* Free TXBUF so main can queue the next character.
            MOVE.B  #1,TxRDY
            CLR.B   TxEMT

* Calculate even parity.
* Toggle D3 for each 1 among the seven data bits.
            MOVEQ   #0,D3
            MOVEQ   #6,D2

PARITY_LOOP:
            LSR.B   #1,D1
            BCC     PARITY_NEXT
            EORI.B  #1,D3

PARITY_NEXT:
            DBRA    D2,PARITY_LOOP

* Build the complete ten-bit frame.
* Shifting left leaves bit 0 clear for the start bit.
            MOVEQ   #0,D1
            MOVE.B  CURRENT,D1
            LSL.W   #1,D1

            TST.B   D3
            BEQ     PARITY_ZERO
            BSET    #8,D1

PARITY_ZERO:
            BSET    #9,D1
            MOVE.W  D1,SHIFTREG
            MOVE.B  #FRAME_BITS,BITSLEFT

* Fall through to send the start bit in this same interrupt.

SEND_BIT:
* Extract the next bit into D4.
            MOVEQ   #0,D4
            MOVE.W  SHIFTREG,D1
            MOVE.B  D1,D4
            ANDI.B  #1,D4

* Advance the private shift register.
            LSR.W   #1,D1
            MOVE.W  D1,SHIFTREG

* Put the transmitted bit into LED 0.
            BSR     UPDATE_LEDS

* Print the bit as ASCII '0' or '1'.
            MOVEQ   #TASK_PUTCH,D0
            MOVEQ   #48,D1
            ADD.B   D4,D1
            TRAP    #15

            SUBQ.B  #1,BITSLEFT
            BEQ     FRAME_DONE

* Print a separator after:
*   start bit:      9 bits remain
*   last data bit:  2 bits remain
*   parity bit:     1 bit remains
            CMPI.B  #9,BITSLEFT
            BEQ     PRINT_SPACE

            CMPI.B  #2,BITSLEFT
            BEQ     PRINT_SPACE

            CMPI.B  #1,BITSLEFT
            BEQ     PRINT_SPACE

            BRA     ISR_DONE

PRINT_SPACE:
            MOVEQ   #TASK_PUTCH,D0
            MOVEQ   #32,D1
            TRAP    #15
            BRA     ISR_DONE

FRAME_DONE:
* The stop bit has been sent.
* Print two spaces, the character in quotes, and a newline.
            MOVEQ   #TASK_PUTCH,D0

            MOVEQ   #32,D1
            TRAP    #15
            MOVEQ   #32,D1
            TRAP    #15

            MOVEQ   #39,D1
            TRAP    #15

            MOVEQ   #0,D1
            MOVE.B  CURRENT,D1
            TRAP    #15

            MOVEQ   #39,D1
            TRAP    #15

            MOVEQ   #13,D1
            TRAP    #15
            MOVEQ   #10,D1
            TRAP    #15

* If another character is waiting, leave TxEMT clear.
* Its start bit will be sent on the next interrupt.
            TST.B   TxRDY
            BEQ     ISR_DONE

* Both the buffer and shift register are now empty.
            MOVE.B  #1,TxEMT
            BRA     ISR_DONE

SEND_IDLE:
* An idle line transmits 1, but idle bits are not printed.
            MOVEQ   #1,D4
            BSR     UPDATE_LEDS
            MOVE.B  #1,TxEMT

ISR_DONE:
            MOVEM.L (SP)+,D0-D7/A0-A6
            RTE

*-----------------------------------------------------------
* Shift the LED history left and insert the bit in D4.
* Registers used here are already saved by TXISR.
*-----------------------------------------------------------
UPDATE_LEDS:
            MOVE.B  LEDPAT,D2
            ADD.B   D2,D2
            OR.B    D4,D2

            MOVE.B  D2,LEDPAT
            MOVEA.L LEDPTR,A0
            MOVE.B  D2,(A0)
            RTS

*-----------------------------------------------------------
* Variables and constants
*-----------------------------------------------------------
LEDPTR      DS.L    1               ; address of the LED bank

TXBUF       DS.B    1               ; transmit buffer (shared)
TxRDY       DS.B    1               ; 1 = TXBUF empty (shared)
TxEMT       DS.B    1               ; 1 = nothing left to send

* Private ISR state.
* BITSLEFT also pads the preceding three bytes so that
* SHIFTREG begins at an even address.
BITSLEFT    DS.B    1               ; unsent bits in active frame
SHIFTREG    DS.W    1               ; complete frame, shifted right
CURRENT     DS.B    1               ; character currently being sent
LEDPAT      DS.B    1               ; latest eight transmitted bits

MESSAGE     DC.B    'Hello, 68K!',0

            END     START

*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

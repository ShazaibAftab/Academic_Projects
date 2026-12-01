*-----------------------------------------------------------
* Title        : SafeDivide.X68
* Student Name : Shazaib Aftab
* Date         : 2026/11/17
* Lab Section  : 0210
* Description  : Question 2 - Recovering from a Run-Time Error
*-----------------------------------------------------------

        MEMORY  ROM 0,1023
LEDS    EQU     $E00010          

*-----------------------------------------------------------
* Useful TRAP #15 tasks:
*   13  display the NULL-terminated string at (A1), then CR, LF
*   14  display the NULL-terminated string at (A1)
*   15  display the unsigned number in D1.L in the base in D2.B
*   17  display the string at (A1), then the number in D1.L
*   18  display the string at (A1), then read a number into D1.L
*   32  hardware: with D1.B = 2, returns the LED address in D1.L
*-----------------------------------------------------------

*-----------------------------------------------------------
* Main program
*-----------------------------------------------------------
        ORG     $1000
START:                              ; first instruction of program

* Put system initialization code here:

        MOVE.B  #32,D0          ;open hardware window
        CLR.B   D1
        TRAP    #15

        MOVE.B  #32,D0          ;enable exceptions
        MOVE.B  #5,D1
        TRAP    #15

        CLR.L   DZCOUNT         ;clear error counter
        MOVE.B  #0,LEDS         ;turn LEDs off

        ANDI.W  #$DFFF,SR       ;enter user mode

* Put the user program here:

INPUT_LOOP:
        LEA     PROMPT1,A1      ;ask for dividend
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0
        TRAP    #15

        TST.L   D1              ;negative number quits
        BMI     QUIT

        MOVE.L  D1,D3           ;save dividend

        LEA     PROMPT2,A1      ;ask for divisor
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0
        TRAP    #15

        MOVE.L  D1,D4           ;save divisor

        TST.L   D4
        BMI     BAD_DIVISOR

        CMPI.L  #65535,D4       ;DIVU uses a word divisor
        BHI     BAD_DIVISOR

        MOVE.L  D3,D1
        DIVU.W  D4,D1           ;perform unsigned division

        BCS     DIV_ZERO        ;C set by exception handler
        BVS     DIV_OVERFLOW    ;quotient too large

        MOVE.L  D1,D5           ;save quotient and remainder

        LEA     QMSG,A1         ;print quotient
        MOVE.B  #14,D0
        TRAP    #15

        MOVEQ   #0,D1
        MOVE.W  D5,D1
        MOVE.B  #3,D0
        TRAP    #15

        LEA     RMSG,A1         ;print remainder
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.L  D5,D1
        SWAP    D1              ;remainder is upper word
        ANDI.L  #$FFFF,D1
        MOVE.B  #3,D0
        TRAP    #15

        LEA     CRLF,A1
        MOVE.B  #13,D0
        TRAP    #15

        BRA     INPUT_LOOP

DIV_ZERO:
        LEA     DZTXT,A1        ;zero-divide error message
        MOVE.B  #13,D0
        TRAP    #15
        BRA     INPUT_LOOP

DIV_OVERFLOW:
        LEA     OVTXT,A1        ;overflow error message
        MOVE.B  #13,D0
        TRAP    #15
        BRA     INPUT_LOOP

BAD_DIVISOR:
        LEA     BADTXT,A1       ;invalid divisor
        MOVE.B  #13,D0
        TRAP    #15
        BRA     INPUT_LOOP

QUIT:
        SIMHALT                 ;halt simulator

* Messages used by the user program
PROMPT1 DC.B    'Dividend (negative to quit): ',0
PROMPT2 DC.B    'Divisor: ',0
QMSG    DC.B    'Quotient = ',0
RMSG    DC.B    '   Remainder = ',0
DZTXT   DC.B    'Error: division by zero',0
OVTXT   DC.B    'Error: quotient does not fit in 16 bits (overflow)',0
BADTXT  DC.B    'Error: divisor must be between 0 and 65535',0

*-----------------------------------------------------------
* Zero-divide exception handler
*-----------------------------------------------------------
        ORG     $400

* Put your exception handler here

DIVZERO_HANDLER:
        MOVEM.L D0-D7/A0-A6,-(SP)  ;save all working registers

        ORI.W   #1,60(SP)          ;set C in saved SR

        LEA     DZMSG,A1           ;display resume message
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.L  62(SP),D1          ;saved return PC
        MOVE.B  #16,D2             ;hexadecimal
        MOVE.B  #15,D0
        TRAP    #15

        LEA     CRLF,A1
        MOVE.B  #13,D0
        TRAP    #15

        ADDQ.L  #1,DZCOUNT         ;count zero-divide errors

        MOVE.L  DZCOUNT,D0
        MOVE.B  D0,LEDS           ;display count in binary

        MOVEM.L (SP)+,D0-D7/A0-A6  ;restore registers
        RTE                        ;resume after DIVU

* Put the handler's variables here

DZCOUNT DC.L    0

* Messages used by the handler
DZMSG   DC.B    '*** Zero-divide exception: resuming at $',0
CRLF    DC.B    0                   ; empty string

*-----------------------------------------------------------
* Vector table
*-----------------------------------------------------------

* Put the address of your exception handler in the vector table here

        ORG     $14
        DC.L    DIVZERO_HANDLER

        END     START               ; last line of source




*~Font name~Courier New~
*~Font size~14~
*~Tab type~1~
*~Tab size~4~

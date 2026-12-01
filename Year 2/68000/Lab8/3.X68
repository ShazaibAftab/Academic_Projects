*-----------------------------------------------------------
* Title        : TimerTick.X68
* Student Name : Shazaib Aftab
* Date         : 2026/11/17
* Lab Section  : 0210
* Description  : Question 3
*-----------------------------------------------------------

        MEMORY  ROM 0,1023          

*-----------------------------------------------------------
* Useful TRAP #15 task 32 (hardware) sub-tasks:
*   D1.B = 0  display the hardware window
*   D1.B = 1  return the address of the 7-segment display in D1.L
*             (left-most digit; each digit is one word further on)
*   D1.B = 2  return the address of the LEDs in D1.L
*   D1.B = 3  return the address of the toggle switches in D1.L
*   D1.B = 5  enable exception processing
*   D1.B = 6  set the Auto IRQ timer:
*               D2.B bit 7 = 1 to enable, bits 6-0 = IRQ level
*               D3.L = interval in milliseconds
*-----------------------------------------------------------
* Main program
*-----------------------------------------------------------
        ORG     $1000
START:                              ; first instruction of program

* Put system initialization code here (supervisor mode):

        MOVE.B  #32,D0          ;open hardware window
        CLR.B   D1
        TRAP    #15

        MOVE.B  #32,D0          ;enable exceptions
        MOVE.B  #5,D1
        TRAP    #15

        MOVE.B  #32,D0          ;get 7-segment address
        MOVE.B  #1,D1
        TRAP    #15
        MOVE.L  D1,D2
        ADD.L   #14,D1          ;rightmost digit
        MOVE.L  D1,SEG1_ADDR
        ADD.L   #12,D2          ;digit to its left
        MOVE.L  D2,SEG2_ADDR

        MOVE.B  #32,D0          ;get LED address
        MOVE.B  #2,D1
        TRAP    #15
        MOVE.L  D1,LED_ADDR

        MOVE.B  #32,D0          ;get switch address
        MOVE.B  #3,D1
        TRAP    #15
        MOVE.L  D1,SW_ADDR

        CLR.W   TICKS           ;reset timer counters
        CLR.L   SECONDS
        CLR.W   CURRENT         ;task 1 starts first

        MOVEA.L LED_ADDR,A0
        CLR.B   (A0)            ;turn off LEDs

        LEA     TASK1_STACK_END,A0   ;Load Task 1's top-of-stack address into A0
        MOVE    A0,USP               ;task 1 user stack
        LEA     TASK2_STACK_END,A0   ;Load Task 2's top-of-stack address into A0
        MOVE.L  A0,TASK2_USP         ;Load Task 2's top-of-stack address into A0
        MOVE.L  #USER_TASK2,TASK2_PC ;Set Task 2's saved Program Counter to its entry function
        CLR.W   TASK2_SR             ;task 2 starts in user mode

        MOVE.B  #32,D0          ;set automatic timer
        MOVE.B  #6,D1
        MOVE.B  #$85,D2         ;enable level 5 interrupt
        MOVE.L  #100,D3         ;one tick every 100 ms
        TRAP    #15

        ANDI.W  #$D8FF,SR       ;user mode, interrupt mask 0

* Put user code here:

USER_TASK1:
        MOVEA.L SW_ADDR,A0
        MOVEA.L SEG1_ADDR,A1
        MOVE.B  (A0),D0         ;copy switches to rightmost digit
        MOVE.B  D0,(A1)
        BRA     USER_TASK1

USER_TASK2:
        MOVEA.L SW_ADDR,A0
        MOVEA.L SEG2_ADDR,A1
        MOVE.B  (A0),D0         ;show inverse on next digit
        NOT.B   D0
        MOVE.B  D0,(A1)
        BRA     USER_TASK2

        SIMHALT                 ; halt simulator


*-----------------------------------------------------------
* Interrupt handlers
*-----------------------------------------------------------
        ORG     $400

* Put your level-5 (timer) interrupt handler here

IRQ5_HANDLER:
        MOVEM.L D0-D7/A0-A6,-(SP) ;save all task registers

        ADDQ.W  #1,TICKS        ;count 100 ms ticks
        CMPI.W  #10,TICKS
        BNE     SWITCH_TASK

        CLR.W   TICKS
        ADDQ.L  #1,SECONDS      ;one second elapsed
        MOVEA.L LED_ADDR,A0
        MOVE.L  SECONDS,D0
        MOVE.B  D0,(A0)         ;display seconds in binary

SWITCH_TASK:
        TST.W   CURRENT
        BNE     SAVE_TASK2

        LEA     TASK1_REGS,A0   ;save task 1 registers
        BRA     SAVE_REGS

SAVE_TASK2:
        LEA     TASK2_REGS,A0   ;save task 2 registers

SAVE_REGS:
        MOVEA.L SP,A1
        MOVEQ   #14,D0          ;15 longwords

SAVE_LOOP:
        MOVE.L  (A1)+,(A0)+
        DBRA    D0,SAVE_LOOP

        TST.W   CURRENT
        BNE     SAVE_FRAME2

        MOVE.W  60(SP),TASK1_SR ;save task 1 SR
        MOVE.L  62(SP),TASK1_PC ;save task 1 PC
        MOVE    USP,A0
        MOVE.L  A0,TASK1_USP
        BRA     LOAD_TASK2

SAVE_FRAME2:
        MOVE.W  60(SP),TASK2_SR
        MOVE.L  62(SP),TASK2_PC
        MOVE    USP,A0
        MOVE.L  A0,TASK2_USP
        BRA     LOAD_TASK1

LOAD_TASK1:
        CLR.W   CURRENT
        LEA     TASK1_REGS,A0
        MOVE.W  TASK1_SR,60(SP)
        MOVE.L  TASK1_PC,62(SP)
        MOVEA.L TASK1_USP,A1
        MOVE    A1,USP
        BRA     RESTORE_REGS

LOAD_TASK2:
        MOVE.W  #1,CURRENT
        LEA     TASK2_REGS,A0
        MOVE.W  TASK2_SR,60(SP)
        MOVE.L  TASK2_PC,62(SP)
        MOVEA.L TASK2_USP,A1
        MOVE    A1,USP

RESTORE_REGS:
        MOVEA.L SP,A1
        MOVEQ   #14,D0

RESTORE_LOOP:
        MOVE.L  (A0)+,(A1)+     ;install next task registers
        DBRA    D0,RESTORE_LOOP

        MOVEM.L (SP)+,D0-D7/A0-A6
        RTE                      ;resume chosen task
        
* Put your level-7 (clock reset) interrupt handler here

IRQ7_HANDLER:
        MOVEM.L D0/A0,-(SP)    ;save working registers
        CLR.W   TICKS
        CLR.L   SECONDS
        MOVEA.L LED_ADDR,A0
        CLR.B   (A0)           ;reset LEDs
        MOVEM.L (SP)+,D0/A0
        RTE
        
* Put the handlers' variables here

TICKS       DC.W    0
SECONDS     DC.L    0
CURRENT     DC.W    0
SEG1_ADDR   DC.L    0
SEG2_ADDR   DC.L    0
LED_ADDR    DC.L    0
SW_ADDR     DC.L    0

TASK1_REGS  DS.L    15
TASK1_SR    DC.W    0
TASK1_PC    DC.L    0
TASK1_USP   DC.L    0

TASK2_REGS  DS.L    15
TASK2_SR    DC.W    0
TASK2_PC    DC.L    USER_TASK2
TASK2_USP   DC.L    0

TASK1_STACK DS.B    256
TASK1_STACK_END:
TASK2_STACK DS.B    256
TASK2_STACK_END:

*-----------------------------------------------------------
* Vector table
*-----------------------------------------------------------

* Put the addresses of your interrupt handlers in the vector table here

        ORG     $74
        DC.L    IRQ5_HANDLER

        ORG     $7C
        DC.L    IRQ7_HANDLER
        
        END     START               ; last line of source





*~Font name~Courier New~
*~Font size~14~
*~Tab type~1~
*~Tab size~4~

*-----------------------------------------------------------
* Title        : levels.X68
* Student Name : Shazaib Aftab
* Lab Section  : 0210
* Description  : Demonstrate nested interrupts at levels 1-7.
*-----------------------------------------------------------

            ORG     $1000

START:
* Supervisor mode, with interrupts masked during setup.

            MOVE.W  #$2700,SR

* Disable any Auto IRQ timers left from another program.

            MOVEQ   #32,D0
            MOVEQ   #6,D1
            MOVEQ   #0,D2
            TRAP    #15

* Install the seven autovector handlers.

            MOVE.L  #ISR1,$64
            MOVE.L  #ISR2,$68
            MOVE.L  #ISR3,$6C
            MOVE.L  #ISR4,$70
            MOVE.L  #ISR5,$74
            MOVE.L  #ISR6,$78
            MOVE.L  #ISR7,$7C

* Show the hardware window.

            MOVEQ   #32,D0
            MOVEQ   #0,D1
            TRAP    #15

* Enable simulator exception processing.

            MOVEQ   #32,D0
            MOVEQ   #5,D1
            TRAP    #15

* Set the interrupt mask to zero.
* Preserve the other status-register bits.

            ANDI.W  #$F8FF,SR

MAIN:
            BRA     MAIN

*-----------------------------------------------------------
* Level 1
*-----------------------------------------------------------

ISR1:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START1,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END1,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 2
*-----------------------------------------------------------

ISR2:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START2,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END2,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 3
*-----------------------------------------------------------

ISR3:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START3,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END3,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 4
*-----------------------------------------------------------

ISR4:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START4,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END4,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 5
*-----------------------------------------------------------

ISR5:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START5,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END5,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 6
*-----------------------------------------------------------

ISR6:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START6,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END6,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Level 7
*-----------------------------------------------------------

ISR7:
            MOVEM.L D0-D1/D7/A1,-(SP)

            LEA     START7,A1
            MOVEQ   #13,D0
            TRAP    #15

            BSR     DELAY

            LEA     END7,A1
            MOVEQ   #13,D0
            TRAP    #15

            MOVEM.L (SP)+,D0-D1/D7/A1
            RTE

*-----------------------------------------------------------
* Exactly $1000000 iterations, with one NOP per iteration.
* D7 is saved by each ISR so nesting preserves the counter.
*-----------------------------------------------------------

DELAY:
            MOVE.L  #$00100000,D7

DELAY_LOOP:
            NOP
            SUBQ.L  #1,D7
            BNE     DELAY_LOOP
            RTS

*-----------------------------------------------------------
* ASCII 9 is a tab.
* Level n has exactly n-1 leading tabs.
* Task 13 supplies the newline.
*-----------------------------------------------------------

START1      DC.B    'IRQ1 - Starts',0
END1        DC.B    'IRQ1 - Ends',0

START2      DC.B    9,'IRQ2 - Starts',0
END2        DC.B    9,'IRQ2 - Ends',0

START3      DC.B    9,9,'IRQ3 - Starts',0
END3        DC.B    9,9,'IRQ3 - Ends',0

START4      DC.B    9,9,9,'IRQ4 - Starts',0
END4        DC.B    9,9,9,'IRQ4 - Ends',0

START5      DC.B    9,9,9,9,'IRQ5 - Starts',0
END5        DC.B    9,9,9,9,'IRQ5 - Ends',0

START6      DC.B    9,9,9,9,9,'IRQ6 - Starts',0
END6        DC.B    9,9,9,9,9,'IRQ6 - Ends',0

START7      DC.B    9,9,9,9,9,9,'IRQ7 - Starts',0
END7        DC.B    9,9,9,9,9,9,'IRQ7 - Ends',0

            END     START

*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

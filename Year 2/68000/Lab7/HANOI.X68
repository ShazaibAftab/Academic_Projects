*-----------------------------------------------------------
* Title      : Tower of Hanoi - recursive solver
* Written by : Shazaib Aftab
* Date       : 2026/11/10
* Description: The helper binary HANOI.BIN draws the game, reads
*              the keyboard and checks every move. You write the
*              recursive routine Hanoi. Run the program, choose a
*              number of disks, then press S to run your routine.
*-----------------------------------------------------------

*---------- Helper binary ---------------------------------------
HELPER      EQU     $1000
START       EQU     HELPER          
MoveDisk    EQU     HELPER+$06      

            ORG     HELPER
            INCBIN  'HANOI.BIN'
*----------------------------------------------------------------

* Frame offsets 
N           EQU     8
FROM        EQU     10
TO          EQU     12
MOVES       EQU     14
SPARE       EQU     -2

            ORG     $3000
Hanoi:
            LINK    A6,#-2                  ; frame with one word local

*   if n = 0, branch to HanoiDone

            TST.W   N(A6)
            BEQ     HanoiDone

*   spare = 6 - from - to, store it in SPARE(A6)

            MOVE.W  #6,D1
            SUB.W   FROM(A6),D1
            SUB.W   TO(A6),D1
            MOVE.W  D1,SPARE(A6)

*   Hanoi(n-1, from, spare, moves)

            MOVE.L  MOVES(A6),-(SP)
            MOVE.W  SPARE(A6),-(SP)
            MOVE.W  FROM(A6),-(SP)

            MOVE.W  N(A6),D1
            SUBQ.W  #1,D1
            MOVE.W  D1,-(SP)

            JSR     Hanoi
            LEA     10(SP),SP

*   MoveDisk(from, to)

            MOVE.W  TO(A6),-(SP)
            MOVE.W  FROM(A6),-(SP)

            JSR     MoveDisk
            ADDQ.L  #4,SP

*   add 1 to the longword at address moves

            MOVEA.L MOVES(A6),A1
            ADDQ.L  #1,(A1)

*   Hanoi(n-1, spare, to, moves)

            MOVE.L  MOVES(A6),-(SP)
            MOVE.W  TO(A6),-(SP)
            MOVE.W  SPARE(A6),-(SP)

            MOVE.W  N(A6),D1
            SUBQ.W  #1,D1
            MOVE.W  D1,-(SP)

            JSR     Hanoi
            LEA     10(SP),SP

HanoiDone:
            UNLK    A6
            RTS

            END     START


*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

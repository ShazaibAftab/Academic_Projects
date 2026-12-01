*-----------------------------------------------------------
* Title        : 3-Question.X68
* Student Name : Shazaib Aftab
* Date         : 2026/10/06
* Lab Section  : 0210
* Description  : Use this template to implement Question 3
*-----------------------------------------------------------


            ORG    $1000
START:                                 

*** Place your code below
        CLR.L   D0
        CLR.L   D1

        MOVE.B  DATA_0,D0

        MOVE.B  DATA_1,D1
        ADD.B   D1,D0

        CLR.L   D1
        MOVE.B  DATA_2,D1
        ADD.B   D1,D0

        CLR.L   D1
        MOVE.B  DATA_3,D1
        ADD.B   D1,D0

        MOVE.B  D0,SUM


        CLR.L   D0
        CLR.L   D1

        MOVE.B  DATA_0,D0
        MOVE.B  DATA_3,D1

        EOR.B   D1,D0
        ASL.B   #2,D0

        MOVE.B  D0,OPM


        CLR.L   D0
        CLR.L   D1

        MOVE.B  DATA_1,D0
        MOVE.B  DATA_2,D1

        OR.B    D1,D0
        LSR.B   #1,D0

        MOVE.B  D0,IPM


        CLR.L   D0
        CLR.L   D1

        MOVE.B  OPM,D0
        MOVE.B  IPM,D1

        AND.B   D1,D0
        NOT.B   D0
        LSL.B   #1,D0

        MOVE.B  D0,MOP


        CLR.L   D0
        CLR.L   D1

        MOVE.B  MOP,D0

        MOVE.B  SUM,D1
        SUB.B   D1,D0

        CLR.L   D1
        MOVE.B  OPM,D1
        SUB.B   D1,D0

        CLR.L   D1
        MOVE.B  IPM,D1
        SUB.B   D1,D0

        NOT.B   D0

        MOVE.B  D0,CHECKSUM

        SIMHALT                     ;halt simulator


**** Define binary pattern and create symbol for address of LED array 

            ORG     $2000
DATA_0      DC.B    1
DATA_1      DC.B    3
DATA_2      DC.B    10
DATA_3      DC.B    15

SUM         DS.B    1
OPM         DS.B    1
IPM         DS.B    1
MOP         DS.B    1

CHECKSUM    DS.B    1

        END     START                   ;last line of source








*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

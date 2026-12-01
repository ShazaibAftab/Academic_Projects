
*---------------------------------------------------------------
* Title : Light Up LEDs
* Date  : Fall 2026
*---------------------------------------------------------------

LEDs    EQU     $E00010

        ORG     $8000
START
        MOVE.L  #32,D0          ;open hardware window
        CLR.B   D1
        TRAP    #15

        MOVE.B  #0,LEDs         ;start with LEDs off

INPUT
        LEA     MSG,A1          ;display prompt
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0           ;read number into D1
        TRAP    #15

        MOVE.B  D1,LEDs         ;update LEDs

        BRA     INPUT           ;repeat for next number

        ORG     $9000
MSG     DC.B    'Enter a number (0-255): ',0

        END     START

*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

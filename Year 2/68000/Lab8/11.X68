*-----------------------------------------------------------
* Title        : 1.X68
* Student Name : Shazaib Aftab
* Date         : 2026/11/17
* Lab Section  : 0210
* Description  :
*-----------------------------------------------------------

        MEMORY  ROM 0,1023
LEDs    EQU     $E00010
        ORG    $1000
        
START:                  ; first instruction of program

* Put program code here

        MOVE.B  #32,D0          ;open hardware window
        CLR.B   D1
        TRAP    #15

        MOVE.B  #32,D0          ;enable exceptions
        MOVE.B  #5,D1
        TRAP    #15

        MOVE.B  #$FF,LEDs       ;start with all LEDs on

        ANDI.W  #$DFFF,SR       ;switch to user mode
        TRAP    #2              ;call our handler

        SIMHALT                 ;halt simulator

        ORG     $400

TRAP2_HANDLER:
        MOVE.L  D0,-(SP)        ;save D0

        MOVE.W  4(SP),D0        ;read saved SR
        ANDI.W  #$2000,D0       ;check previous S bit
        BEQ     FROM_USER

        MOVE.B  #$FF,LEDs       ;supervisor: LEDs on
        BRA     TRAP_DONE

FROM_USER:
        MOVE.B  #0,LEDs         ;user: LEDs off

TRAP_DONE:
        MOVE.L  (SP)+,D0        ;restore D0
        RTE                     ;return from exception

* Put variables and constants here

        ORG     $88
        DC.L    TRAP2_HANDLER   ;TRAP #2 vector

    END    START        ; last line of source




*~Font name~Courier New~
*~Font size~14~
*~Tab type~1~
*~Tab size~4~

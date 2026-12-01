*-----------------------------------------------------------
* Title        : duart.X68
* Student Name : Shazaib Aftab
* Date         : 2026/11/24
* Lab Section  : 0210
* Description  : Use this template to implement the DUART program
*-----------------------------------------------------------

printASCII  EQU     $2D0E
DUART       EQU     $A001
MR1A        EQU     0*2
MR2A        EQU     1*2
SRA         EQU     2*2
CSRA        EQU     3*2
CRA         EQU     4*2
RBA         EQU     5*2

    ORG $2000
INITIALIZE
    INCBIN 'duart_h.BIN'
    ORG     $4000
START:                   ;first instruction of program
    BSR     INITIALIZE
*   YOUR CODE HERE

    MOVEA.L #DUART,A0

* Configure channel A:
* MR1A = 7 data bits, even parity.
* MR2A = normal operation, one stop bit.
* CSRA = 4800 baud for receive and transmit.
* CRA  = enable receiver and transmitter.

    MOVE.B  #$02,MR1A(A0)
    MOVE.B  #$07,MR2A(A0)
    MOVE.B  #$99,CSRA(A0)
    MOVE.B  #$05,CRA(A0)

* Poll bit 0 of the status register: RxRDY.
* Keep waiting while no received character is available.

RX_WAIT:
    BTST    #0,SRA(A0)
    BEQ     RX_WAIT

* Read the character and stop if it is the null terminator.

    MOVEQ   #0,D0
    MOVE.B  RBA(A0),D0
    BEQ     RX_DONE
    
* The supplied helper displays D0.B and acknowledges
* the received character in its simulated interface.

    JSR     printASCII
    BRA     RX_WAIT

RX_DONE:
            SIMHALT

*   END OF YOUR CODE

    END    START        ;last line of source




























*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

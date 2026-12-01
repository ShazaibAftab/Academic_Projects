*-----------------------------------------------------------
* Title        : 1-Question.X68
* Student Name : Shazaib Aftab
* Date         : 2026/10/06
* Lab Section  : 0210
* Description  : Use this template to implement Question 1
*-----------------------------------------------------------
*
* Put Student integrity pledge here

    
            ORG    $1000
START:                                 

* Place your program instructions below
            CLR.W   D0              ; D0 = running sum
            CLR.W   D1              ; D1 = current digit

            MOVE.B  _SID+0,D1
            SUB.B   #$30,D1         ; ASCII -> numeric digit
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+1,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+2,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+3,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+4,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+5,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            CLR.W   D1
            MOVE.B  _SID+6,D1
            SUB.B   #$30,D1
            ADD.W   D1,D0

            MOVE.W  D0,_SUM             ; store final sum which is 32 (decimal) or $0020 (hexadecimal)

            SIMHALT                     ;halt simulator


* Update SID and create _SUM below (at the correct memory location)

_SUM        DS.W    1

            END     START                   ;last line of source






*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

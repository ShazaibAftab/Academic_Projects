*-----------------------------------------------------------
* Title        : 2-Question.X68
* Student Name : Shazaib Aftab
* Date         : 2026/10/06
* Lab Section  : 0210
* Description  : Use this template to implement Question 2
*-----------------------------------------------------------


            ORG    $1000
START:                                  

* Write your program instructions below
            CLR.L   D0
            CLR.L   D1

            MOVE.W  _SID,D0         ; D0 = 1549

            DIVU    #10,D0
            SWAP    D0              ; remainder moves into low word
            ADD.W   D0,D1           ; sum += 9
            SWAP    D0              ; quotient moves back into low word
            ANDI.L  #$0000FFFF,D0   ; keep quotient = 154

            DIVU    #10,D0          ;
            SWAP    D0
            ADD.W   D0,D1           ; sum = 9 + 4 = 13
            SWAP    D0
            ANDI.L  #$0000FFFF,D0   ; D0 = 15

            DIVU    #10,D0          ;
            SWAP    D0
            ADD.W   D0,D1           ; sum = 13 + 5 = 18
            SWAP    D0
            ANDI.L  #$0000FFFF,D0   ; D0 = 1

            DIVU    #10,D0          ;
            SWAP    D0
            ADD.W   D0,D1           ; sum = 18 + 1 = 19

            MOVE.B  D1,_SUM         ; _SUM = 19 = $0013
            
            SIMHALT                     ;halt simulator


* Create _SID and _SUM (at the correct address) below

            ORG     $8000

_SID        DC.W    1549
_SUM        DS.B    1
    
            END     START                   ;last line of source








*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

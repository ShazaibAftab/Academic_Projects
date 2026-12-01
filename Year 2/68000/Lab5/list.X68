*---------------------------------------------------------------
* Title : List
* Date  : Fall 2026
*---------------------------------------------------------------
        
        ORG     $8000
START
        LEA     LIST,A0          ;pointer to list
        MOVE    #$7FFF,D0        ;initialize to max word
        MOVE    #$8000,D4        ;initialize maximum to min word
        MOVE    LENGTH,D3        ;initialize index counter
AGAIN
        BEQ     DONE             ;last word? goto DONE
        MOVE    (A0)+,D2         ;load next in list
        CMP     D0,D2            ;compare next with min 
        BGE     NOTMIN           ;next>=min? goto greater
        MOVE    D2,D0            ;min=next
NOTMIN
        CMP     D4,D2            ;compare next with max
        BLE     NOTMAX           ;next<=max? skip
        MOVE    D2,D4            ;max=next
NOTMAX
        SUB     #1,D3            ;decrement counter
        BRA     AGAIN            ;do it again!
DONE
        MOVE    D0,D5            ;save minimum

        LEA     MSG_MIN,A1       ;display minimum message
        MOVE.B  #14,D0
        TRAP    #15

        MOVE    D5,D1            ;print minimum
        EXT.L   D1
        MOVE.B  #3,D0
        TRAP    #15

        LEA     MSG_MAX,A1       ;display maximum message
        MOVE.B  #14,D0
        TRAP    #15

        MOVE    D4,D1            ;print maximum
        EXT.L   D1
        MOVE.B  #3,D0
        TRAP    #15

        MOVE    D5,D0            ;restore minimum in D0
        SIMHALT      

        ORG     $9000
LIST    DC.W    1,-2,3,-4,5,-6,7,-8  ;list of word values
LENGTH  DC.W    (LENGTH-LIST)/2  ;length of the list
MSG_MIN DC.B    'Minimum value: ',0
MSG_MAX DC.B    13,10,'Maximum value: ',0
        END     START








*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

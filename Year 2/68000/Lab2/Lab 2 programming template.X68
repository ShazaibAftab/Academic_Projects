*-----------------------------------------------------------
* Title      : Lab 2 programing question
* Written by :
* Date       :
* Description: Use this template to help you complete the programming question for Lab 2
*-----------------------------------------------------------
    ORG    $1000
START:                 
    
* Write your code here:
    CLR.L   D0              ; D0 will hold the running total
    CLR.L   D1              ; clear D1 before loading bytes

    MOVE.B  DATA_0,D1
    ADD.L   D1,D0

    MOVE.B  DATA_1,D1
    ADD.L   D1,D0

    MOVE.B  DATA_2,D1
    ADD.L   D1,D0

    MOVE.B  DATA_3,D1
    ADD.L   D1,D0

    NOT.L   D0              ; negate/complement the total
    MOVE.L  D0,CHECKSUM     ; store 32-bit checksum

    SIMHALT             ; halt simulator

* You may change the values below to different ones in order to test your program 
* Do not change the names of the lables
* Note that we can define a binary number using a `%`, an octal variable using an `@`, and a hexadecimal value using a `$` 
          ORG     $2000
DATA_0    DC.B    245       
DATA_1    DC.B    %11011011
DATA_2    DC.B    $46
DATA_3    DC.B    @347       
CHECKSUM  DS.L    1

    END    START

*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

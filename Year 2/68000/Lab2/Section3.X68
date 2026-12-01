    ORG    $1000
START:            
            
    MOVE.W  num1,D0    
    ADD.W   num2,D0   
    ADD.W   num3,D0     
    MOVE.W  D0,sum   

    SIMHALT             
    
num1    DC.W    12145       
num2    DC.W    6878       
num3    DC.W    46514       
sum     DS.W    1

    END    START






*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

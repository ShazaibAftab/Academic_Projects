*-----------------------------------------------------------
* Title      : Template for Question 3: Pong
* Written by : Shazaib Aftab
* Date       : 2026/10/27
* Description: Ping Pong Game
*-----------------------------------------------------------
*
* Put Student integrity pledge here



**** Do not alter the code below

BALL_X_VEL  EQU     $15F8               ;Label for accsssing ball horizontal velocity
BALL_Y_VEL  EQU     $15FA               ;Label for accessing ball vertical velocity
            ORG     $1000
            INCBIN  'Pong.BIN'
            

            ORG     $9000        
START       JMP     $1000
            ORG     $8000
        

**** Start your code here

            CMPI.W  #8,D0
            BLS     ZONE_TOP

            CMPI.W  #17,D0
            BLS     ZONE_UP1

            CMPI.W  #26,D0
            BLS     ZONE_UP2

            CMPI.W  #35,D0
            BLS     ZONE_CENTER

            CMPI.W  #44,D0
            BLS     ZONE_DOWN1

            CMPI.W  #53,D0
            BLS     ZONE_DOWN2

            MOVEQ   #3,D1
            BRA     UPDATE_BALL

ZONE_TOP
            MOVEQ   #-3,D1
            BRA     UPDATE_BALL

ZONE_UP1
            MOVEQ   #-2,D1
            BRA     UPDATE_BALL

ZONE_UP2
            MOVEQ   #-1,D1
            BRA     UPDATE_BALL

ZONE_CENTER
            MOVEQ   #0,D1
            BRA     UPDATE_BALL

ZONE_DOWN1
            MOVEQ   #1,D1
            BRA     UPDATE_BALL

ZONE_DOWN2
            MOVEQ   #2,D1

UPDATE_BALL
            MOVE.W  D1,BALL_Y_VEL      ;set vertical velocity
            NEG.W   BALL_X_VEL        ;reverse horizontal velocity

**** End your code here            
  

            RTS                     ;Leave this instruction
            END START


















*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

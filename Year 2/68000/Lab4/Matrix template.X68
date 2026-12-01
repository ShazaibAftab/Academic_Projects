*---------------------------------------------------------------
* Title      : Lab 4 matrix problem
*---------------------------------------------------------------

CODE    EQU     $8000              ;program starts at $8000
DATA    EQU     $9000              ;start of data
NCOLS   EQU     4                  ;number of columns in matrix     
     
        ORG     CODE      

* Prompt user to enter row number (0-3)

START:
        LEA     MSG,A1             ;A1 points to MSG1
        MOVE.B  #14,D0             ;display string
        TRAP    #15                ;system call
        MOVE.B  #4,D0              ;read row number from keyboard into D1
        TRAP    #15                ;system call
        MOVE.L  D1,D2              ;save row number


* Prompt user to enter column number (0-3)      
  * You can reuse the code above to do this

        LEA     MSG_COL1,A1
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0
        TRAP    #15
        MOVE.L  D1,D3
      
* Load array element at matrix[row][column]

        LSL.W   #2,D2
        ADD.W   D3,D2
        LSL.W   #2,D2

        LEA     MATRIX,A0
        MOVE.L  0(A0,D2.W),D4

* Now do the same thing for the 2nd element

        LEA     MSG_ROW2,A1
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0
        TRAP    #15
        MOVE.L  D1,D2

        LEA     MSG_COL2,A1
        MOVE.B  #14,D0
        TRAP    #15

        MOVE.B  #4,D0
        TRAP    #15
        MOVE.L  D1,D3

        LSL.W   #2,D2
        ADD.W   D3,D2
        LSL.W   #2,D2

        LEA     MATRIX,A0
        MOVE.L  0(A0,D2.W),D5

        MULU.W  D5,D4
        
* Display array element product on console

        LEA     MSG_Done,A1        ;A0 points to MSG_Done
        MOVE.B  #14,D0             ;display string
        TRAP    #15                ;system call

        MOVE.L  D4,D1              ;move product into D1

        ; This will print the contents of D1
        MOVE.B  #3,D0              ;display array element
        TRAP    #15                ;system call
        
        SIMHALT                    ;halt simulator
     
     
* Statically allocate 4 x 4 matrix       
        ORG     DATA
MATRIX  DC.L    0,1,2,3            ;store 2-dimensional array
        DC.L    4,5,6,7
        DC.L    8,9,10,11
        DC.L    12,13,14,15


* Put messages to display on console here

MSG         DC.B    'Enter row (0-3) for number 1: ',0
MSG_COL1    DC.B    'Enter column (0-3) for number 1: ',0
MSG_ROW2    DC.B    'Enter row (0-3) for number 2: ',0
MSG_COL2    DC.B    'Enter column (0-3) for number 2: ',0
MSG_Done    DC.B    'The product of these two elements is: ',0
        
        END    START        






*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~8~

*-----------------------------------------------------------
* 2030 lab 4 array programing problem
*-----------------------------------------------------------
    ORG    $1000
START:                  ; first instruction of program

* Put program code here

    LEA     ARRAY_IN,A2
    LEA     FLIPED_SIGN,A3

    CLR.W   D3                  ;start at offset 0
    MOVE.W  #ARRAY_LEN-1,D4

FLIP_LOOP:
    MOVE.W  0(A2,D3.W),D1       ;read array element
    NEG.W   D1                  ;flip sign
    MOVE.W  D1,0(A3,D3.W)       ;store result

    ADDQ.W  #2,D3               ;next word offset
    DBRA    D4,FLIP_LOOP


    LEA     ARRAY_IN,A2
    LEA     REVERSE+16,A3       ;point past the last output word

    MOVE.W  #ARRAY_LEN-1,D4

REVERSE_LOOP:
    MOVE.W  (A2)+,D1            ;read forward
    ADD.W   INCREMENT,D1        ;add increment
    MOVE.W  D1,-(A3)            ;store backward

    DBRA    D4,REVERSE_LOOP
    
    ; Code to output the contents of the array onto the teminal
    ; You do not need to alter this part but can read it if you wish
    
    ; For the base array
    LEA     MSG1,A1             ;A1 points to MSG1
    MOVE.B  #14,D0              ;display string
    TRAP    #15                 ;system call     
    LEA     ARRAY_IN,A0         ; A0 points to start of array
    MOVE.W  #ARRAY_LEN-1,D2     ; loop counter 
    JSR PRINT_LOOP

    ; For the Sign fliped array
    LEA     MSG2,A1             ;A1 points to MSG1
    MOVE.B  #14,D0              ;display string
    TRAP    #15                 ;system call     
    LEA     FLIPED_SIGN,A0         ; A0 points to start of array
    MOVE.W  #ARRAY_LEN-1,D2     ; loop counter 
    JSR PRINT_LOOP

    ;Fliped and ofset array
    LEA     MSG3,A1             ;A1 points to MSG1
    MOVE.B  #14,D0              ;display string
    TRAP    #15                 ;system call     
    LEA     REVERSE,A0         ; A0 points to start of array
    MOVE.W  #ARRAY_LEN-1,D2     ; loop counter 
    JSR PRINT_LOOP


    SIMHALT             ; halt simulator

; This is an assembly function that will print an array pointed to by A0
PRINT_LOOP:
    MOVE.W  (A0)+,D1 ; Read next word with post-increment
    EXT.L   D1            

    ; To print the signed integer in D1.L 
    MOVE.B  #3,D0
    TRAP    #15

    ; To print a , 
    MOVE.B  #',',D1
    MOVE.B  #6,D0
    TRAP    #15

    ; To print a space 
    MOVE.B  #' ',D1
    MOVE.B  #6,D0
    TRAP    #15


    ; Decrement D2 and loop until D2 < 0
    DBRA    D2,PRINT_LOOP


    ;Print a trailing newline
    LEA     NEWLINE,A1
    MOVE.B  #13,D0
    TRAP    #15

    RTS

; Input array of 8 signed 16-bit words:
ARRAY_IN   DC.W   15, -6, 42, -18, 0, 9, -3, 30
ARRAY_LEN  EQU    8
INCREMENT  DC.W   5

; I/O
NEWLINE    DC.B    0
MSG1       DC.B    'Original array: ',0
MSG2       DC.B    'Sign fliped array: ',0
MSG3       DC.B    'Fliped and ofset array: ',0

; Output arrays
FLIPED_SIGN DS.W   ARRAY_LEN          ; Buffer to hold elements from even indices
REVERSE     DS.W   ARRAY_LEN          ; Buffer to hold modified elements in reverse order
    END    START                      ; last line of source



*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

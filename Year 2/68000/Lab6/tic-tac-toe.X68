*-----------------------------------------------------------
* Title        : Tic-Tac-Toe.X68
* Student Name : Shazaib Aftab
* Date         : 03/11/2026
* Lab Section  : 0210
* Description  : Use this template to implement the game
*-----------------------------------------------------------
*
* Put Student integrity pledge here
    
            ORG    $1000
_MAIN:                  

            
            jsr     setup_board         ;put digits 1-9 into squares

LOOP        jsr     display_board       ;display board on console
            jsr     get_move            ;player X goes first - get pointer to selected square
            move.b  #'X',(a0)           ;put X in square pointed at by A0
            jsr     display_board       ;update board with new square containing X
            jsr     line                ;check for a winning line and exit if found
            
            jsr     get_move            ;player Y's turn - get pointer to selected square
            move.b  #'Y',(a0)           ;put Y in square pointed ab by A0
            jsr     display_board       ;update board with new square containing X
            jsr     line                ;check for a winning line and exit if found

            bra     LOOP 

** end of main subroutine


** all subroutines follow below
          
**************************************************************
* setup_board: puts digits 1-9 into the board data structure *   
*                                                            *
*      ENTER: no parameters                                  * 
*       EXIT: no return value(s)                             *
*       Uses: no subroutines                                 *
**************************************************************
setup_board:
            lea     board,a0            ;put address of board in a0
            move.b  #9,d0               ;count 9 squares
            move.b  #'1',d1             ;put ascii code for '1' into d1
L1          move.b  d1,(a0)+            ;save it in the current square
            add.b   #1,d1               ;get next ascii digit
            cmpi.b  #'9',d1             ;repeat for remaining digits
            bls     L1                  
            rts      


*************************************************************
* display_board: show board in top-left corner of console   *   
*                                                           *
*      ENTER: no parameters                                 * 
*       EXIT: no return value(s)                            *
*       Uses: display_row, display_line subroutines         *
*************************************************************                                                                                                                            
display_board:
            
            ;set cursor position in console to (0,0) -- upper left corner
            
            clr.l   d1                  ;COL = 0 (high byte) ROW = 0 (low byte)
            move.b  #11,d0              ;task 11
            trap   #15                  ;call operating system

            ;draw board one line at a time             
            lea     board,a0            ;put address of board in a0 
            jsr     display_row         ;show first row of board
            jsr     display_line        ;show line separator
            jsr     display_row         ;show first row of board
            jsr     display_line        ;show line separator
            jsr     display_row         ;show first row of board
            rts


*************************************************************
* display_row: display 3 squares in curent row on consol    *   
*                                                           *
*      ENTER: A0 contains address of first square in row    * 
*       EXIT: no return value(s)                            *
*       Uses: display_square, display_char subroutines      *
*************************************************************      
display_row:
            move.b  #' ',d1
            jsr     display_char
            jsr     display_square
            move.b  #' ',d1
            jsr     display_char
            move.b  #'|',d1
            jsr     display_char
            move.b  #' ',d1
            jsr     display_char
            jsr     display_square
            move.b  #' ',d1
            jsr     display_char
            move.b  #'|',d1
            jsr     display_char
            move.b  #' ',d1
            jsr     display_char
            jsr     display_square
            jsr     newline  
            rts
            

*************************************************************
* display_line: display separator line on console           *
*                                                           *
*      ENTER: no parameters                                 * 
*       EXIT: no return value(s)                            *
*       Uses: newline, display_char subroutines             *
*************************************************************  
display_line:
            move.b  #'-',d1
            jsr     display_char
            jsr     display_char
            jsr     display_char
            move.b  #'+',d1
            jsr     display_char

            move.b  #'-',d1
            jsr     display_char
            jsr     display_char
            jsr     display_char
            move.b  #'+',d1
            jsr     display_char
            
            move.b  #'-',d1
            jsr     display_char
            jsr     display_char
            jsr     display_char
            
            jsr     newline
            rts


*************************************************************
* newline: send carriage return, linefeed chars to console  *
*                                                           *
*      ENTER: no parameters                                 * 
*       EXIT: no return value(s)                            *
*       Uses: display_char subroutine                       *
*************************************************************  
newline:
            move.b  #$d,d1          ;carriage retrun
            jsr     display_char    ;send to console
            move.b  #$a,d1          ;linefeed
            jsr     display_char    ;send to console
            rts
            
            
*************************************************************
* display_square: display X or Y square on console          *
*                                                           *
*      ENTER: A0 contains address of square                 * 
*       EXIT: A0 incremented to point to next square        *
*       Uses: display_char subroutine                       *
*************************************************************  
display_square:
            move.b  (a0)+,d1        ;get char in square
            jsr     display_char    ;display char
            rts


*************************************************************
* display_char: send ASCII character to console             *
*                                                           *
*      ENTER: character in D1.B                             * 
*       EXIT: no return value(s)                            *
*       Uses: no subroutines, calls OS routines             *
*************************************************************  
display_char:

        movem.l d0/d1,-(sp)         ;save working registers
        move.b  #6,d0               ;task number 6
        trap    #15                 ;call operating system
        movem.l (sp)+,d0/d1         ;restore registers
        rts

    
*************************************************************
* read_char: read key from keyboard with NO echo            *
*                                                           *
*       ENTER: no parameters                                 * 
*       EXIT: ASCII value of key in D1.B                    *
*       Uses: no subroutines, calls OS I/O routines         *
*************************************************************  
read_char:
        
        ;start by turning off keyboard echo
        clr.b   d1                  ;set lower byte to zero
        move.b  #12,d0              ;select task 12
        trap    #15                 ;call OS
        
        ;now read a single ascii character into D1.B
        move.b  #5,d0               ;select task 5  
        trap    #15                 ;call OS
        rts
        
        
        
line:
            lea     board,a0            ;point to board

            ;first row
            move.b  0(a0),d1
            cmp.b   1(a0),d1
            bne     CHECK_ROW2
            cmp.b   2(a0),d1
            beq     LINE_WIN

CHECK_ROW2
            move.b  3(a0),d1
            cmp.b   4(a0),d1
            bne     CHECK_ROW3
            cmp.b   5(a0),d1
            beq     LINE_WIN

CHECK_ROW3
            move.b  6(a0),d1
            cmp.b   7(a0),d1
            bne     CHECK_COL1
            cmp.b   8(a0),d1
            beq     LINE_WIN

CHECK_COL1
            move.b  0(a0),d1
            cmp.b   3(a0),d1
            bne     CHECK_COL2
            cmp.b   6(a0),d1
            beq     LINE_WIN

CHECK_COL2
            move.b  1(a0),d1
            cmp.b   4(a0),d1
            bne     CHECK_COL3
            cmp.b   7(a0),d1
            beq     LINE_WIN

CHECK_COL3
            move.b  2(a0),d1
            cmp.b   5(a0),d1
            bne     CHECK_DIAG1
            cmp.b   8(a0),d1
            beq     LINE_WIN

CHECK_DIAG1
            move.b  0(a0),d1
            cmp.b   4(a0),d1
            bne     CHECK_DIAG2
            cmp.b   8(a0),d1
            beq     LINE_WIN

CHECK_DIAG2
            move.b  2(a0),d1
            cmp.b   4(a0),d1
            bne     LINE_DONE
            cmp.b   6(a0),d1
            beq     LINE_WIN

LINE_DONE
            moveq   #8,d2               ;check all 9 squares

CHECK_FULL
            move.b  0(a0,d2.w),d1       ;read square

            cmpi.b  #'X',d1             ;check if occupied
            beq     NEXT_SQUARE

            cmpi.b  #'Y',d1
            bne     NO_DRAW             ;empty square found

NEXT_SQUARE
            dbra    d2,CHECK_FULL       ;check next square

            move.b  #'D',d1
            jsr     display_char
            move.b  #'r',d1
            jsr     display_char
            move.b  #'a',d1
            jsr     display_char
            move.b  #'w',d1
            jsr     display_char

            simhalt                     ;end game

NO_DRAW
            rts                         ;continue playing

LINE_WIN
            jsr     display_char        ;display X or Y

            move.b  #' ',d1
            jsr     display_char
            move.b  #'w',d1
            jsr     display_char
            move.b  #'i',d1
            jsr     display_char
            move.b  #'n',d1
            jsr     display_char
            move.b  #'s',d1
            jsr     display_char

            simhalt                     ;end game
        
        
        
get_move:

GET_KEY
            jsr     read_char           ;read a key

            cmpi.b  #27,d1
            beq     EXIT_GAME

            cmpi.b  #'1',d1             ;check lower limit
            bcs     GET_KEY

            cmpi.b  #'9',d1             ;check upper limit
            bhi     GET_KEY

            moveq   #0,d0
            move.b  d1,d0
            subi.b  #'1',d0             ;convert ASCII to offset

            lea     board,a0
            adda.w  d0,a0               ;point to selected square

            cmpi.b  #'X',(a0)
            beq     GET_KEY

            cmpi.b  #'Y',(a0)
            beq     GET_KEY

            rts                         ;return square address

EXIT_GAME   simhalt






* Allocate memory for 3x3 board data structure

           org     $A000
board      ds.b    9           
           end    _MAIN        ; last line of source



*~Font name~Courier New~
*~Font size~14~
*~Tab type~1~
*~Tab size~4~

*-----------------------------------------------------------
* Title        : Connect3.X68
* Student Name : Shazaib Aftab
* Date         : 03/11/2026
* Lab Section  : 0210
* Description  : Template for Connect 3 (4x4 grid game)
*-----------------------------------------------------------
    
            ORG    $1000
_MAIN:                  

            
            jsr     setup_board         ;put initial characters into squares

LOOP        jsr     display_board       ;display 4x4 board on console
            jsr     get_move            ;player X goes first - get pointer to selected square
            move.b  #'X',(a0)           ;put X in square pointed at by A0
            jsr     display_board       ;update board with new square containing X
            jsr     check_win           ;check for a winning line of 3 and exit if found
            
            jsr     get_move            ;player O's turn - get pointer to selected square
            move.b  #'O',(a0)           ;put O in square pointed at by A0
            jsr     display_board       ;update board with new square containing O
            jsr     check_win           ;check for a winning line of 3 and exit if found

            bra     LOOP 

** end of main subroutine


** all subroutines follow below
          
**************************************************************
* setup_board: initializes 4x4 board data structure          *   
*                                                            *
*      ENTER: no parameters                                  * 
*       EXIT: no return value(s)                             *
*       Uses: no subroutines                                 *
**************************************************************
setup_board:
            lea     board,a0            
            move.b  #10,d0              
            move.b  #'0',d1             
L1          move.b  d1,(a0)+            
            add.b   #1,d1               
            subq.b  #1,d0
            bne     L1   
            move.b  #6,d0              
            move.b  #'A',d1             
L2          move.b  d1,(a0)+            
            add.b   #1,d1               
            subq.b  #1,d0
            bne     L2                
            rts      


*************************************************************
* display_board: show 4x4 board in top-left corner of console*   
*                                                           *
*      ENTER: no parameters                                 * 
*       EXIT: no return value(s)                            *
*       Uses: display_row, display_line subroutines         *
*************************************************************                                                                                                                            
display_board:         
            ;set cursor position in console to (0,0)       
            clr.l   d1                  ;COL = 0 (high byte) ROW = 0 (low byte)
            move.b  #11,d0              ;task 11
            trap    #15                 ;call operating system

            ;draw 4x4 board one row and separator at a time             
            lea     board,a0            ;put address of board in a0 
            jsr     display_row         ;show row 1
            jsr     display_line        ;show separator line
            jsr     display_row         ;show row 2
            jsr     display_line        ;show separator line
            jsr     display_row         ;show row 3
            jsr     display_line        ;show separator line
            jsr     display_row         ;show row 4
            rts


*************************************************************
* display_row: display 4 squares in current row on console  *   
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
* display_line: display separator line for 4x4 on console   *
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
            move.b  #$d,d1          ;carriage return
            jsr     display_char    ;send to console
            move.b  #$a,d1          ;linefeed
            jsr     display_char    ;send to console
            rts
            
            
*************************************************************
* display_square: display character in square on console    *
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
*      ENTER: no parameters                                 * 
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
        

*************************************************************
* get_move: gets valid player move and returns pointer in A0*
*                                                           *
*      ENTER: no parameters                                 *
*       EXIT: A0 contains address of selected board square  *
*       Uses: read_char, SIMHALT                            *
*************************************************************
get_move:

COL_KEY     jsr     read_char           ;read column input

            cmpi.b  #27,d1
            beq     COL_QUIT

            cmpi.b  #'0',d1             ;check lower limit
            bcs     COL_KEY

            cmpi.b  #'3',d1             ;check upper limit
            bhi     COL_KEY

            moveq   #0,d0
            move.b  d1,d0
            subi.b  #'0',d0             ;convert ASCII to column

            lea     board,a0
            adda.w  d0,a0
            adda.w  #12,a0              ;start at bottom row

            moveq   #3,d2               ;check four rows

COL_FIND
            cmpi.b  #'X',(a0)
            beq     COL_ABOVE

            cmpi.b  #'O',(a0)
            beq     COL_ABOVE

            rts                         ;return empty square

COL_ABOVE
            suba.w  #4,a0               ;move up one row
            dbra    d2,COL_FIND

            bra     COL_KEY             ;column full, try again

COL_QUIT
            simhalt


*************************************************************
* check_win: checks for 3-in-a-row winning line             *
*                                                           *
*      ENTER: no parameters                                 *
*       EXIT: exits via SIMHALT if win found, else returns  *
*       Uses: display_char, SIMHALT                         *
*************************************************************
check_win:
            lea     board,a0            ;point to board
            moveq   #0,d2               ;square offset
            moveq   #0,d3               ;row number
            moveq   #0,d5               ;occupied square count

WIN_ROW
            moveq   #0,d4               ;column number

WIN_SQUARE
            move.b  0(a0,d2.w),d1       ;read square

            cmpi.b  #'X',d1             ;check for a token
            beq     WIN_TEST
            cmpi.b  #'O',d1
            bne     WIN_NEXT

WIN_TEST
            addq.w  #1,d5               ;count occupied square

            ;check horizontal line
            cmpi.w  #1,d4
            bgt     WIN_VERTICAL

            cmp.b   1(a0,d2.w),d1
            bne     WIN_VERTICAL
            cmp.b   2(a0,d2.w),d1
            beq     WIN_FOUND

WIN_VERTICAL
            ;check vertical line
            cmpi.w  #1,d3
            bgt     WIN_NEXT

            cmp.b   4(a0,d2.w),d1
            bne     WIN_DIAG_RIGHT
            cmp.b   8(a0,d2.w),d1
            beq     WIN_FOUND

WIN_DIAG_RIGHT
            ;check downward right diagonal
            cmpi.w  #1,d4
            bgt     WIN_DIAG_LEFT

            cmp.b   5(a0,d2.w),d1
            bne     WIN_DIAG_LEFT
            cmp.b   10(a0,d2.w),d1
            beq     WIN_FOUND

WIN_DIAG_LEFT
            ;check downward left diagonal
            cmpi.w  #2,d4
            blt     WIN_NEXT

            cmp.b   3(a0,d2.w),d1
            bne     WIN_NEXT
            cmp.b   6(a0,d2.w),d1
            beq     WIN_FOUND

WIN_NEXT
            addq.w  #1,d2               ;next square
            addq.w  #1,d4               ;next column

            cmpi.w  #4,d4
            blt     WIN_SQUARE

            addq.w  #1,d3               ;next row
            cmpi.w  #4,d3
            blt     WIN_ROW

            cmpi.w  #16,d5              ;board full?
            beq     WIN_TIE

            rts                         ;no winner yet

WIN_FOUND
            jsr     display_char        ;display X or O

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

            simhalt

WIN_TIE
            move.b  #'T',d1
            jsr     display_char
            move.b  #'i',d1
            jsr     display_char
            move.b  #'e',d1
            jsr     display_char

            simhalt


* Allocate memory for 4x4 board data structure (16 bytes)

           org     $A000
board      ds.b    16          
           end    _MAIN        ; last line of source


*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

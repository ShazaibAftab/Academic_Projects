*-----------------------------------------------------------
* Title        : Mandelbrot.X68
* Student Name : Shazaib Aftab
* Date         : 2026/11/10
* Lab Section  : 0210
* Description  : Use this template to implement the iterate subroutine
*-----------------------------------------------------------

FP_mul  EQU $1088

    ORG     $1000
START
    INCBIN 'N4.BIN'
*   YOUR CODE HERE      *

Iterate:
        LINK    A6,#-20
        MOVEM.L D0/D1/A1,-(SP)

* Parameters:
*   8(A6)  = x
*   12(A6) = y
*   16(A6) = address of iteration
*
* Locals:
*   -4(A6)  = a
*   -8(A6)  = b
*   -12(A6) = a squared
*   -16(A6) = b squared
*   -20(A6) = next a

* Configure graphics on the first pixel only.
* The helper starts at screen coordinate (639,479),
* corresponding to x = 159 and y = 129.

        CMPI.L  #159,8(A6)
        BNE     ITER_INIT
        CMPI.L  #129,12(A6)
        BNE     ITER_INIT

        MOVE.L  #$028001E0,D1
        MOVEQ   #33,D0
        TRAP    #15

ITER_INIT:
        CLR.L   -4(A6)
        CLR.L   -8(A6)

        MOVEA.L 16(A6),A1
        CLR.L   (A1)

ITER_LOOP:
        MOVEA.L 16(A6),A1
        CMPI.L  #100,(A1)
        BGE     ITER_DONE

* aSquared = FP_mul(a,a)

        MOVE.L  -4(A6),-(SP)
        MOVE.L  -4(A6),-(SP)
        JSR     FP_mul
        LEA     8(SP),SP
        MOVE.L  D0,-12(A6)

* bSquared = FP_mul(b,b)

        MOVE.L  -8(A6),-(SP)
        MOVE.L  -8(A6),-(SP)
        JSR     FP_mul
        LEA     8(SP),SP
        MOVE.L  D0,-16(A6)

* Stop if aSquared + bSquared >= 4.
* Fixed-point representation of 4 is 1024.

        MOVE.L  -12(A6),D1
        ADD.L   -16(A6),D1
        CMPI.L  #1024,D1
        BGE     ITER_DONE

* nextA = aSquared - bSquared + x

        MOVE.L  -12(A6),D1
        SUB.L   -16(A6),D1
        ADD.L   8(A6),D1
        MOVE.L  D1,-20(A6)

* b = 2 * FP_mul(a,b) + y
* Both operands must still contain their old values.

        MOVE.L  -4(A6),-(SP)
        MOVE.L  -8(A6),-(SP)
        JSR     FP_mul
        LEA     8(SP),SP

        MOVE.L  D0,D1
        ADD.L   D1,D1
        ADD.L   12(A6),D1
        MOVE.L  D1,-8(A6)

* a = nextA

        MOVE.L  -20(A6),-4(A6)

* (*iteration)++

        MOVEA.L 16(A6),A1
        ADDQ.L  #1,(A1)

        BRA     ITER_LOOP

ITER_DONE:
        MOVEM.L (SP)+,D0/D1/A1
        UNLK    A6
        RTS

*   END OF YOUR CODE    *    
    END    START        ; last line of source












*~Font name~Courier New~
*~Font size~10~
*~Tab type~1~
*~Tab size~4~

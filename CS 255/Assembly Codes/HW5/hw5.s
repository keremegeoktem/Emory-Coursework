/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
.global main
.data

a:        .word -7890

.text

main:


/*******************************************************************
*
* Write the assembler instruction to each question after the
* CORRESPONDING LABEL:
*                       Q1, Q2, Q3, ..... Q10
* Define the variable for each question after the
* CORRESPONDING LABEL:
*                       v1, v2, v3, ..... v10
*
* The v1, v2,.. labels are towards the end of the file,
*
* *** Failure to do so will result in point dedections !!! ***
*******************************************************************/

/*******************************************************************
* Put your assembler instructions AFTER this line
*******************************************************************/

/**************************************************************************
* Define an uninitialized byte variable at label v1 (see the end of
* this file) and  write the assembler instruction at label Q1 to
* move the byte value 120 into this variable.
*
* Do NOT forget to SKIP some horizontal space (or use TAB) !!!
**************************************************************************/
Q1:
        mov r0, #120
        movw r1, #:lower16: v1
        movt r1, #:upper16: v1
        strb r0, [r1]


/**************************************************************************
* Define an initialized byte variable at label v2 with initial value -27
* and write the assembler instructions at label Q2 to move the byte value
* at memory location B into this variable.
*
**************************************************************************/
Q2:
        movw r2, #:lower16:B
        movt r2, #:upper16:B
        ldrb r3, [r2]

        movw r2, #:lower16: v2
        movt r2, #:upper16: v2
        strb r3, [r2]


/**************************************************************************
* Define an initialized byte variable at label v3 with initial value 52
* and write the assembler instructions at label Q3 to move the byte value
* of the sum of v1 and v2
* into this variable.
**************************************************************************/
Q3:
        movw r5, #:lower16:v1
        movt r5, #:upper16:v1

        ldrsb r4, [r5]

        movw r6, #:lower16:v2
        movt r6, #:upper16:v2

        ldrsb r5, [r6]
        
        add r4, r4, r5
        movw r5, #:lower16:v3
        movt r5, #:upper16:v3
        strb r4, [r5]



/**************************************************************************
* Define an initialized byte variable at label v4 with initial value -63
* and write the assembler instructions at label Q4 to move the value
* from S to this variable - you should see -26 moved
**************************************************************************/
Q4:
        movw r6, #:lower16:S
        movt r6, #:upper16:S
        ldrsh r5, [r6]

        movw r6, #:lower16:v4
        movt r6, #:upper16:v4
        strb r5, [r6]




/**************************************************************************
* Define an uninitialized short variable at label v5 and write
* the assembler instructions at label Q5 to move the short value 1267
* into this variable.
**************************************************************************/
Q5:
        movw r6, #1267
        movw r7, #:lower16:v5
        movt r7, #:upper16:v5
        strh r6, [r7]


/**************************************************************************
* Define an initialized short variable at label v6 with initial value 8721
* and write the assembler instructions at label Q6 to move the short value
* at memory location S into this variable
**************************************************************************/
Q6:
        movw r7, #:lower16:S
        movt r7, #:upper16:S
        ldrsh r6, [r7]

        movw r7, #:lower16:v6
        movt r7, #:upper16:v6
        strh r6, [r7]



/**************************************************************************
* Define an initialized short variable at label v7 with initial value -9123
* and write the assembler instructions at label Q7 to move the sum of
* v5 and v6
* into this variable.
**************************************************************************/
Q7:
        movw r8, #:lower16:v5
        movt r8, #:upper16:v5
        ldrsh r7, [r8]

        movw r8, #:lower16: v6
        movt r8, #:upper16:v6
        ldrsh r9, [r8]

        add r7, r7, r9

        movw r8, #:lower16: v7
        movt r8, #:upper16:v7
        strh r7, [r8]


/**************************************************************************
* Define an uninitialized int variable at label v8 and write the assembler
* instructions at label Q8 to move the int value -246800 into this variable.
**************************************************************************/
Q8:
        movw r9, #:lower16:-246800
        movt r9, #:upper16:-246800

        movw r10, #:lower16:v8
        movt r10, #:upper16:v8
        str r9, [r10]




/**************************************************************************
* Define an initialized int variable at label v9 with initial value 10341
* and write the assembler instructions at label Q9 to move the int value
* at memory location L into this variable.
**************************************************************************/
Q9:
        movw r10, #:lower16:L
        movt r10, #:upper16:L
        ldr r11, [r10]

        movw r10, #:lower16:v9
        movt r10, #:upper16:v9
        str r11,[r10]


/**************************************************************************
* Define an initialized int variable at label v10 with initial value 5000
* and write the assembler instructions at label Q10 to move the sum of
* v8 and v9
**************************************************************************/
Q10:
        movw r10, #:lower16:v8
        movt r10, #:upper16:v8
        ldr r12, [r10]

        movw r10, #:lower16: v9
        movt r10, #:upper16:v9
        ldr r13, [r10]

        add r12,r12,r13
        movw r10, #:lower16:v10
        movt r10, #:upper16:v10
        str r12, [r10]



End:
	nop
	nop

/*************************************************
* Write your variable definitions here...
*
* Do NOT forget to SKIP some space (or use TAB) !!!
*************************************************/

.data

v1:     .skip 1


v2:     .byte -27


v3:     .byte 52


v4:     .byte -63


v5:     .skip 2


v6:     .hword 8721


v7:     .hword -9123

        .align 2
v8:     .skip 4


v9:     .word 10341


v10:    .word 5000


/*************************************************
* Don't touch the variables below this line
*************************************************/


        .skip  20

B:      .byte   10
        .skip   1
S:      .hword  -26
L:      .word   842

.end


/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
    .global main


main:
    movw r0, #:lower16:a
    movt r0, #:upper16:a
    ldr r1, [r0]
    
    movw r2, #:lower16:r
    movt r2, #:upper16:r
    str r1, [r2]    @ r1 = a

    movw r0, #:lower16:q
    movt r0, #:upper16:q
    mov r1, #0
    str r1, [r0]    @sets q to 0 before loop starts

    bl loop

loop:
    movw r7, #:lower16:r
    movt r7, #:upper16:r
    ldr r1, [r7]    @r1 = r

    movw r3, #:lower16:b
    movt r3, #:upper16:b
    ldr r2, [r3]    @r2 = b

    movw r5, #:lower16:q
    movt r5, #:upper16:q
    ldr r4, [r5]

    cmp r1,r2

    movw r6, #:lower16:ans
    movt r6, #:upper16:ans
    str r4, [r6]
    ldr r0, [r5]    @loads q into r0 before going to End
    blt End

    sub r1,r1,r2
    add r4,r4,#1

    str r1, [r7]
    str r4, [r5]

    b loop

End:
    nop

    .data
    .align 2
a:  .word 86
b:  .word 11
q:  .skip 4
r:  .skip 4
ans:    .skip 4
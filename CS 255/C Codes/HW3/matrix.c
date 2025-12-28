/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h>
#include<stdlib.h>

typedef struct {
    int nrows; // number of rows
    int ncols; // number of cols
    int **array;
    } matrix;
    
matrix* matrix_sum(const matrix *m1,const matrix *m2){
    if(m1-> nrows == m2-> nrows && m1 -> ncols == m2 -> ncols){
        //memory allocation for the sum function
        matrix *m3 = malloc(sizeof(matrix));
        m3 -> nrows = m1 -> nrows;
        m3 -> ncols = m1 -> ncols;
        m3 -> array = malloc(m3 -> nrows * sizeof(int*));
        for(int i = 0; i < m3 -> nrows; i++){
            m3 -> array[i] = malloc(m3 -> ncols * sizeof(int));
        }

        //actual sum function
        for(int i = 0; i < m3-> nrows; i++){
            for(int j = 0; j < m3 -> ncols; j++){
                m3 ->array[i][j] = m1 -> array[i][j] + m2 -> array[i][j];
            }
        }
        return m3;
    }
    else{
        fprintf(stderr, "Addition dimension mismatch: m1 is %d by %d and m2 is %d by %d\n", m1 ->nrows, m1 -> ncols, m2 -> nrows, m2 -> ncols);
        return NULL;
    }
}

matrix* matrix_prod(const matrix *m1, const matrix *m2){
    //memory allocation for the product function
    if(m1 -> ncols == m2 -> nrows){
        matrix *m3 = malloc(sizeof(matrix));
        m3 ->nrows = m1-> nrows;
        m3 -> ncols = m2 -> ncols;
        m3 -> array = malloc(m3 -> nrows * sizeof(int*));
        for(int i = 0; i < m3 -> nrows; i++){
            m3 -> array[i] = malloc(m3 -> ncols * sizeof(int));
        }

        //actual product function
        for(int i = 0; i < m3 -> nrows; i++){
            for(int j = 0; j < m3 -> ncols; j++){
                int sum = 0;
                for(int z = 0; z < m1 -> ncols; z++){
                    sum+= m1 -> array[i][z] * m2 ->array[z][j];
                }
                m3 -> array[i][j] = sum;
            }
        }
        return m3;
    }
    
    else{
        fprintf(stderr, "Multiplication dimension mismatch: m1 is %d by %d and m2 is %d by %d\n", m1 -> nrows, m1 -> ncols, m2 -> nrows, m2 -> ncols);
        return NULL;
    }
}
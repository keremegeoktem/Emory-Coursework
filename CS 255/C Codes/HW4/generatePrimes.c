/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK, IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h>
#include<stdlib.h>

unsigned char* sieve(int max);
int* sieveToList(int max);

int main(int argc, char *argv[]){
    
    int integer = 0;

    if(argc < 2){
        return 0;
    }

    for(int i = 0; argv[1][i] != '\0'; i++){
        if(argv[1][i] >= '0' && argv[1][i] <= '9'){
            int digit = argv[1][i] - '0';
            integer = integer*10 + digit;
        }
    }
    
    int* list = sieveToList(integer);
    
    for(int i = 0; list[i] != -1; i++){
        printf("%d", list[i]);
        
        if(list[i+1] != -1){
            printf(", ");
        }
        
        else{
            printf("\n");
        }
    }
    free(list);
    return 0;
}
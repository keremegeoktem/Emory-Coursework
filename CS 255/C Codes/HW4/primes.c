/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h>
#include<stdlib.h>

unsigned char* sieve(int max){
    unsigned char* sieve = malloc((max/8)+1);

    for(int i = 0; i < (max/8)+1; i++){
        sieve[i] = 0xFF; //initial every item prime array
    }

    sieve[0] &= ~3; //0 and 1 are set to 0

    for(int i = 2; i*i <= max; i++){
        if(sieve[i/8] & (1 << (i % 8))){
            for(int j = i*i; j <= max; j +=i){
                sieve[j/8] &= ~(1 << (j % 8));
            }
        }
    }

    return sieve;
}
int* sieveToList(int max){
    if(max < 2){
        int* list = malloc(sizeof(int));
        list[0] = -1;
        return list;
    }

    unsigned char* primes = sieve(max);
    int* list = malloc(((max/2)+2)*sizeof(int));
    int index = 0;
    for(int i = 2; i <= max; i++){
        if(primes[i/8] & (1 << (i % 8))){
            list[index] = i;
            index++;
        }
    }
    free(primes);
    list[index] = -1;
    return list;
}
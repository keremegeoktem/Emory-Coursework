/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h>
#include<stdlib.h>

unsigned char* sieve(int max);
int* sieveToList(int max);

int main(int argc, char *argv[]){
    
    
    while(1){
        
        long long int number = 0;
        printf("Integer: ");
        
        int input = getchar();

        if(input == EOF){
            printf("Goodbye!\n");
            break; //this exits the while loop to end the function
        }

        while(input != '\n' && input != EOF){
            if(input >= '0' && input <= '9'){
                    number = number * 10 + (input - '0'); // Convert character to integer
            } 
            else{
                while(getchar() != '\n'); //This is added to make sure there is no leftover characters from the previous input
                break; 
            }

            input = getchar();
        }
        

        int* prime = sieveToList(number);
        int* list = malloc(((number/2)+2)*sizeof(int));
        int index = 0;
        int initialNumber = number;
        int i = 0;

        while(prime[i] != -1 && prime[i] <= number){
            while(number % prime[i] == 0){
                number/= prime[i];
                list[index] = prime[i];
                index++;
            }
            i++;
        }
        if(index == 0){
            printf("%d = %d\n", initialNumber, initialNumber);
            free(prime);
            free(list);
            continue;
        }
        printf("%d = ",initialNumber);
        for(int j = 0; j < index; j++){
            printf("%d", list[j]);
            if(j < index -1){
                printf(" * ");
            }
            else{
                printf("\n");
            }
        }
        free(prime);
        free(list);
        continue;
    }
}
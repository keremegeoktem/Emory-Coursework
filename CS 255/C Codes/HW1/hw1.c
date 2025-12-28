/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h> //for printf 
//Question 1: prime(int) function
void prime(int n){
    if(n <= 0){
        printf("Invalid, enter at least 1");
        return;
    }
    
    int count = 0;
    int first = 0; //I use this to track the first number to avoid putting a comma in front of it
    int number = 2; //the first prime

    while(count < n){
        
        int prime = 1; //every number is assumed to be primed unless we find a divisor

        for(int i = 2; i * i <= number; i++){
            if(number % i == 0){
                prime = 0; //change to 0 to show it is not a prime
                break;
            }
        }    

        if(first == 0 && prime == 1){  
            first++;
            printf("%d", number);
            count++;
        }

        else if(first != 0 && prime == 1){   
            printf(", %d", number);
            count++;
        }
            
        number++;
    } 
    printf("\n");                
}

//Question 2: perfect(int n) function
void perfect(long num){
    if(num == 0){ //I wrote this to avoid 0/0 division error
        printf("Please enter a number bigger than 0"); //any sample text, this wasn't in the problem sheet I just ran into an error when I tried 0
        return;
    }

    int perfect = 0; //we assume a number is not perfect at first
    int sum = 0;//initial sum is 0 as we will add each factor into it

    for(int i = num/2; i > 0; i--){ //we use num/2 as we do not want the number itself in the sum
        if(num%i == 0){
            sum+=i;
        }
    }
    
    if(sum == num){
        perfect = 1;//the condition as described in the problem
    }

    if(perfect == 1){
        printf("%ld is perfect\n", num);
    }

    if(perfect == 0){
        printf("%ld is not perfect\n", num);
    }
}

//Question 3: remove(const char *s) function
void rem(const char *s){ //the problem requires a const char in the parameter so I just created a new char that could be modified
    
    printf("%s\n", s);
    
    char *c = s; //this avoids the error that "const" creates when trying to modify any index of s. Gives a warning but still executes

    for(int i = 0; c[i] != '\0'; i++){
        if(c[i] == 'a' || c[i] == 'e' || c[i] == 'u' || c[i] == 'o' || c[i] == 'i' || c[i] == 'A' || c[i] == 'E' || c[i] == 'U' || c[i] == 'O' || c[i] == 'I'){
            for(int j = i; c[j] != '\0'; j++){
                c[j] = c[j+1];
            }
            i--;
        }
    }
    printf("%s\n", c);
}

//Question 4: nearest(void) function
void nearest(void){
    int input;
    
    while(1){// this loop exists as the function has to continue until EOF is reached
        long long int number = 0;
        int digitCount = 0;//this variable is to check for invalid inputs to restart the function loop
        int prime = 1; //assume all numbers are prime at first, same as problem 1
        
        printf("Enter a positive integer: ");

        while((input = getchar()) != '\n' && input != EOF){
            if(input >= '0' && input <= '9'){
                if(digitCount <= 20){
                    number = number * 10 + (input - '0'); // Convert character to integer
                    digitCount++;
                }

                else{
                    while(getchar() != '\n'); //This is added to make sure there is no leftover characters from the previous input
                    break; 
                }
            } 
        
            else{
                while(getchar() != '\n'); //This is added to make sure there is no leftover characters from the previous input
                digitCount = 0; //this is added to make sure partial input reads are not possible, such as 1234hj6 being read as 1234
                break; 
            }
        }

        if(input == EOF){
            printf("\n");
            break; //this exits the while loop to end the function
        }

        if(digitCount == 0){//this exists for an empty input
            continue;
        }

        if(number < 2){ //this catches numbers below 2, which are invalid
            prime = 0;
            continue;
        }

        else{
            for(long long int i = 2; i*i <= number; i++){
                if(number % i == 0){
                    prime = 0;
                    break;
                }
            }
        }

        if(prime == 1){ //This checks if the input is a prime or not
            printf("The number %lld is prime.\n", number);
            continue;
        }

        long long int lowerNumber = number;
        long long int higherNumber = number;

        while(1){//once again an infinity loop as we have no idea how close the primes are, especially with inputs as big as 20 digits
            lowerNumber--;
            higherNumber++;

            int primeLower = 1;
            int primeHigher = 1;//assumes everything is prime before any checks are done
            
            for(long long int i = 2; i*i <= lowerNumber; i++){
                if(lowerNumber % i == 0){
                    primeLower = 0; //not a prime number
                    break;
                }
            }

            if(primeLower == 1){//The problem says the lowest prime has priority, so this immediately prints and ends the loop if it is the lower one.
                printf("The nearest prime number to %lld is %lld\n", number,lowerNumber);
                break; //exits the second while(1) loop
            }

            for(long long int j = 2; j*j <= higherNumber; j++){
                if(higherNumber % j == 0){
                    primeHigher = 0; //not a prime number
                    break;
                }
            }

            if(primeHigher == 1){
                printf("The nearest prime number to %lld is %lld\n", number, higherNumber);
                break; //exits the second while(1) loop
            }
        }
    }
}
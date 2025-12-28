/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
#include<stdio.h>
#include<stdlib.h>

struct data{
    char *name;
    int item;
};

struct Node{
    struct data item;
    struct Node *next;
};

struct Node *global = NULL;
struct Node *final = NULL;

void enqueue(int item){
    if(global == NULL){
        global = malloc(sizeof(struct Node));
        if(global == NULL){//The memory handling to your question in class, "Think about an item with 1000000000 digits"
            return;
        }
        final = global;
        global -> item.item = item;
        global -> next = NULL;
    }
    else{
        struct Node *current = malloc(sizeof(struct Node));
        if(current == NULL){//The memory handling to your question in class, "Think about an item with 1000000000 digits"
            return;
        }
        final -> next = current;
        final = current;
        final -> item.item = item;
        final-> next = NULL;
    }
}

int dequeue(){
    if(global == NULL){
        return -1;
    }
    
    else if(global -> next == NULL){
        int removedValue = global->item.item;
        free(global);
        global = NULL;
        final = NULL;
        return removedValue;
    }
    
    struct Node* current = global;
    int removedValue = global-> item.item;
    global = global -> next;
    free(current);
    return removedValue;
}
void free_queue(){
    while(global != NULL && global-> next != NULL){    
        struct Node* current = global;
        global = global-> next;
        free(current);
    }

    free(global);
    global = NULL;
    final = NULL;
}
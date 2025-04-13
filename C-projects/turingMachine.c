#include <stdio.h>
#include <string.h>

typedef enum{
    q0, q1, q2, q_accept
} State;

State transition(State currentState, char currentSymbol, char *writeSymbol, char *moveDirection) {
    static int zero_count = 1;
    static int one_count = 2;
    
    switch (currentState) {
        case q0:
            *writeSymbol = '0';
            *moveDirection = 'R';
            return q1;
        
        case q1:
            if (currentSymbol == '_') { 
                for (int i = 0; i < zero_count; i++) {
                    *writeSymbol = '0';  
                    *moveDirection = 'R';  
                }
                zero_count++;
                return q2; 
            }
            break;
        
        case q2:
            if (currentSymbol == '_') {
                for (int i = 0; i < one_count; i++) {
                    *writeSymbol = '1';  
                    *moveDirection = 'R';  
                }
                one_count++;
                return q1; 
            }
            break;

        case q_accept:
            return q_accept;  
        
        default:
            return q_accept;  
    }

    return q_accept; 
}
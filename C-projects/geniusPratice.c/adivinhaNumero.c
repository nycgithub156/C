#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main() {
    srand(time(0));
    int numero_secreto = rand() % 100 + 1;
    int palpite, tentativas = 0;
    time_t inicio, agora;
    
    printf("ADIVINHE O NÚMERO ENTRE 1 E 100 EM MENOS DE 15 SEGUNDOS!\n");
    time(&inicio);
    
    do {
        time(&agora);
        double tempo_passado = difftime(agora, inicio);
        
        if (tempo_passado >= 15.0) {
            printf("\nTEMPO ESGOTADO! Era %d.\n", numero_secreto);
            return 0;
        }
        
        printf("\nTempo restante: %.0f segundos | Seu palpite: ", 15 - tempo_passado);
        scanf("%d", &palpite);
        tentativas++;
        
        if (palpite < numero_secreto) printf("MAIOR!\n");
        else if (palpite > numero_secreto) printf("MENOR!\n");
        
    } while (palpite != numero_secreto);
    
    printf("\nPARABÉNS! Você acertou em %d tentativas e %.1f segundos!\n", 
           tentativas, difftime(agora, inicio));
    return 0;
}
#include <stdio.h>
#include <time.h>
#include <stdlib.h>

int main() {
    int acertos = 0;
    time_t inicio, fim;
    double tempo_limite = 10.0;
    
    printf("RESPONDA O MAIS RÁPIDO POSSÍVEL!\n");
    time(&inicio);
    
    while (1) {
        time(&fim);
        if (difftime(fim, inicio) >= tempo_limite) break;
        
        int a = rand() % 10 + 1;
        int b = rand() % 10 + 1;
        int operacao = rand() % 3; 
        
        int resposta, resposta_correta;
        char operador;
        
        switch (operacao) {
            case 0: operador = '+'; resposta_correta = a + b; break;
            case 1: operador = '-'; resposta_correta = a - b; break;
            case 2: operador = 'x'; resposta_correta = a * b; break;
        }
        
        printf("\nQuanto é %d %c %d? ", a, operador, b);
        scanf("%d", &resposta);
        
        if (resposta == resposta_correta) {
            printf("Correto!\n");
            acertos++;
        } else {
            printf("Errado! Era %d\n", resposta_correta);
        }
    }
    
    printf("\nFIM DO TEMPO! Você acertou %d questões em 10 segundos.\n", acertos);
    return 0;
}
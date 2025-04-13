#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#define N 100000

int countingFunc();
void convergenceFunc(int count[]);

int main() 
{
    int count[6] = {0, 0, 0, 0, 0, 0}; 

    countingFunc(count);

    convergenceFunc(count);

    return 0;
}

int countingFunc(int count[]) 
{
    srand(time(NULL));

    for (int i = 0; i < N; i++) 
    {
        int res = rand() % 6; 
        count[res]++;          
    }

    printf("Resultados dos lançamentos (Total: %d lançamentos):\n", N);
    for (int i = 0; i < 6; i++) {
        printf("Numero %d: %d vez(es)\n", i + 1, count[i]);
    }

    return 0;
}

void convergenceFunc(int count[])
{
    float prob_esperada = 1.0 / 6.0;

    printf("\nVerificando a convergência das probabilidades para N = %d lançamentos:\n", N);
    
    for (int i = 0; i < 6; i++) 
    {
        float prob_real = (float) count[i] / N;  
        float erro = fabs(prob_real - prob_esperada);  
        printf("Numero %d: Probabilidade Real = %.4f, Erro = %.4f\n", i + 1, prob_real, erro);
    }
}

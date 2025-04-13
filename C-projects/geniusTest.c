#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <unistd.h>

int main() 
{
    srand(time(NULL));

    int num1 = rand() % 50 + 1;
    int num2 = rand() % 50 + 1;

    printf("Números gerados: %d e %d\n", num1, num2);

    printf("Aguardando 15 segundos...\n");
    sleep(10);

    int produto = num1 * num2;
    printf("O produto de %d e %d é: %d\n", num1, num2, produto);

    return 0;
}
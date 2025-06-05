#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <math.h>
#include <time.h>
#include <stdbool.h>

// Constantes do sistema
#define TAM_MAX 1000
#define PROB_ALEATORIEDADE 0.15
#define NUM_ITERACOES 3

// Estrutura para armazenar análise de frequência
typedef struct {
    char caractere;
    int frequencia;
    double probabilidade;
} FrequenciaCaractere;

// Funções matemáticas básicas
bool ehPrimo(int n) {
    if (n <= 1) return false;
    if (n == 2) return true;
    if (n % 2 == 0) return false;
    
    for (int i = 3; i <= sqrt(n); i += 2)
        if (n % i == 0) return false;
    return true;
}

int proximoPrimoProbabilistico(int n) {
    // Adiciona um elemento probabilístico na escolha do primo
    int incremento = 1 + rand() % 5; // Incremento aleatório entre 1 e 5
    n += incremento;
    
    while (!ehPrimo(n)) {
        // 80% de chance de incremento padrão, 20% de salto maior
        if ((rand() % 100) < 80) {
            n++;
        } else {
            n += 5 + rand() % 10;
        }
    }
    return n;
}

// Função para análise de frequência (usada para equalização probabilística)
void analisarFrequencia(const char *texto, FrequenciaCaractere *freq, int *tamanho) {
    int contagem[256] = {0};
    int len = strlen(texto);
    
    // Contagem de caracteres
    for (int i = 0; i < len; i++) {
        contagem[(unsigned char)texto[i]]++;
    }
    
    // Calcular probabilidades
    *tamanho = 0;
    for (int i = 0; i < 256; i++) {
        if (contagem[i] > 0) {
            freq[*tamanho].caractere = (char)i;
            freq[*tamanho].frequencia = contagem[i];
            freq[*tamanho].probabilidade = (double)contagem[i] / len;
            (*tamanho)++;
        }
    }
}

// Função para equalização probabilística
void equalizarProbabilidades(char *texto, FrequenciaCaractere *freq, int tamanhoFreq) {
    int len = strlen(texto);
    double probMedia = 1.0 / 256.0; // Probabilidade alvo para cada caractere
    
    for (int i = 0; i < len; i++) {
        // Encontrar a frequência deste caractere
        for (int j = 0; j < tamanhoFreq; j++) {
            if (freq[j].caractere == texto[i]) {
                // Se a probabilidade for maior que a média, aplicar transformação
                if (freq[j].probabilidade > probMedia * 1.5) {
                    // 30% de chance de substituir por caractere aleatório
                    if ((rand() % 100) < 30) {
                        texto[i] = rand() % 256;
                    }
                }
                break;
            }
        }
    }
}

// Função para adicionar ruído controlado probabilisticamente
void adicionarRuido(char *texto, double intensidade) {
    int len = strlen(texto);
    int numAlteracoes = len * intensidade;
    
    for (int i = 0; i < numAlteracoes; i++) {
        int pos = rand() % len;
        // Alteração probabilística: 70% muda 1 bit, 30% muda completamente
        if ((rand() % 100) < 70) {
            texto[pos] ^= (1 << (rand() % 8));
        } else {
            texto[pos] = rand() % 256;
        }
    }
}

// Função de cifração com múltiplas iterações probabilísticas
void cifrarProbabilistico(char *texto, int chavePublica, int n) {
    FrequenciaCaractere freq[256];
    int tamanhoFreq;
    
    for (int iter = 0; iter < NUM_ITERACOES; iter++) {
        // Análise de frequência
        analisarFrequencia(texto, freq, &tamanhoFreq);
        
        // Equalização probabilística
        equalizarProbabilidades(texto, freq, tamanhoFreq);
        
        // Aplicar transformação modular básica
        for (int i = 0; i < strlen(texto); i++) {
            long long resultado = 1;
            for (int j = 0; j < chavePublica; j++) {
                resultado = (resultado * texto[i]) % n;
            }
            texto[i] = resultado % 256;
        }
        
        // Adicionar ruído aleatório (probabilidade controlada)
        if ((rand() % 100) < (PROB_ALEATORIEDADE * 100)) {
            adicionarRuido(texto, 0.05);
        }
    }
}

// Função de decifração (mais determinística)
void decifrarProbabilistico(char *texto, int chavePrivada, int n) {
    for (int iter = 0; iter < NUM_ITERACOES; iter++) {
        // Aplicar transformação modular inversa
        for (int i = 0; i < strlen(texto); i++) {
            long long resultado = 1;
            for (int j = 0; j < chavePrivada; j++) {
                resultado = (resultado * texto[i]) % n;
            }
            texto[i] = resultado % 256;
        }
    }
}

// Função principal
int main() {
    srand(time(NULL));
    
    int e, d, n;
    // Gerar chaves com primos probabilísticos
    int p = proximoPrimoProbabilistico(rand() % 50 + 10);
    int q = proximoPrimoProbabilistico(rand() % 50 + 10);
    n = p * q;
    int phi = (p - 1) * (q - 1);
    
    e = 65537; // Valor comum para chave pública
    while (mdc(e, phi) != 1) {
        e = proximoPrimoProbabilistico(e);
    }
    
    d = 1;
    while ((d * e) % phi != 1) {
        d++;
    }
    
    printf("Sistema Criptográfico Probabilístico\n");
    printf("Chaves geradas:\n");
    printf("Publica (e, n): (%d, %d)\n", e, n);
    printf("Privada (d, n): (%d, %d)\n", d, n);
    
    char mensagem[TAM_MAX];
    printf("\nDigite a mensagem: ");
    fgets(mensagem, TAM_MAX, stdin);
    mensagem[strcspn(mensagem, "\n")] = '\0';
    
    // Cifração probabilística
    cifrarProbabilistico(mensagem, e, n);
    printf("\nMensagem cifrada (hex): ");
    for (int i = 0; i < strlen(mensagem); i++) {
        printf("%02x ", (unsigned char)mensagem[i]);
    }
    
    // Decifração
    decifrarProbabilistico(mensagem, d, n);
    printf("\n\nMensagem decifrada: %s\n", mensagem);
    
    return 0;
}
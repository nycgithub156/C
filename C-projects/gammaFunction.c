#include <stdio.h>
#include <math.h>
#include <stdlib.h>
#include <unistd.h>

#define N 100

double gammaFunction(double s);

int main()
{
    double s;

    printf("Enter the value of s:\n");
    if (scanf("%lf", &s) != 1 || s <= 0) {
        printf("Invalid input. Please enter a positive value for s.\n");
        return 1;
    }

    printf("Gamma(%lf) = %.6lf\n", s, gammaFunction(s));
    return 0;
}

double gammaFunction(double s)
{
    double product = 1.0;

    for (int k = 1; k < N; k++) {
        product *= k / (s + k);
    }

    return (pow(N, s) / s) * product;
}

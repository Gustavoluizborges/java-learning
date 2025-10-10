algoritmo Exercicio1
    real raio, altura, volume, PI;
    inicio
        escreva("Digite o raio: ");
        leia(raio);
        escreva("Digite a altura: ");
        leia(altura);
        PI = 3.14;

        volume = altura * PI * (raio*raio);

        escreva("O volume do cilindro é: " + volume);
    fim
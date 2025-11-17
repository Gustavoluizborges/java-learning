algoritmo Exercicio3
    inteiro num, i, t;
    real s;
        inicio
            escreva("Digite um número inteiro e positivo")
            leia(num)
            t = 1;
            s= 0;

            enquanto(t <= num){
                s = s + (1.0 / t);
                t++;
            }

            escreva("Resultado da soma é " + s)

        fim
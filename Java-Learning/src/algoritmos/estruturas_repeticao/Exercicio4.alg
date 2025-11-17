algoritmo Exercicio4
    inteiro positivos = 0;
    inteiro negativos = 0;
    real valor;

        inicio
            escreva("Digite valores reais (0 para encerrar):")
            leia(valor)

            se (valor == 0) {
                escreva("Nenhum valor válido foi digitado.");
            }

            real menor = valor;

                    enquanto (valor != 0) {

                        se (valor > 0) {
                            positivos++;
                        } senao {
                            negativos++;
                        }

                        se (valor < menor) {
                            menor = valor;
                        }
                        leia(valor)
                    }

                    escreva("\nRESULTADOS:");
                    escreva("Positivos: " + positivos);
                    escreva("Negativos: " + negativos);
                    escreva("Menor valor digitado: " + menor);
        fim
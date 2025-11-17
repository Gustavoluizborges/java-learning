algoritmo Exercicio2
    inteiro positivos = 0;
    inteiro negativos = 0;
    real menor = 0;
    booleano primeiroValor = verdadeiro;
    inicio
                real valor;
                escreva("Digite valores reais (0 encerra):");

                faça {
                    leia(valor)

                    se (valor != 0) {
                        se (valor > 0) {
                            positivos++;
                        } senao {
                            negativos++;
                        }
                        se (primeiroValor) {
                            menor = valor;
                            primeiroValor = falso;
                        } senao se (valor < menor) {
                            menor = valor;
                        }
                    }

                } enquanto (valor != 0);

                se (primeiroValor) {
                    escreva("Nenhum valor válido foi digitado.");
                } senao {
                    escreva("\nRESULTADOS:");
                    escreva("Positivos: " + positivos);
                    escreva("Negativos: " + negativos);
                    escreva("Menor valor: " + menor);
    fim
algortimo Exercicio1
        real soma = 0;
        inteiro quantidade = 0;

        real valor;
            inicio
                escreva("Digite valores reais (0 encerra):");

                faça {
                    leia(valor)

                    se (valor != 0) {
                        soma += valor;
                        quantidade++;

                        se (valor > maior) {
                            maior = valor;
                        }
                    }

                } enquanto (valor != 0);

                se (quantidade == 0) {
                    escreva("Nenhum valor foi digitado.");
                } senao {
                    real media = soma / quantidade;

                    escreva("\nRESULTADOS:");
                    escreva("Média dos valores: " + media);
                    escreva("Maior valor: " + maior);
            fim
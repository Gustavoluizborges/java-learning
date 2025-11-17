algoritmo Exercicio4
            inteiro qtdPessoas = 0;
            inteiro qtdHomens = 0;
            inteiro mulheresSalarioBaixo = 0;

            inicio
                real somaIdades = 0;
                real somaSalariosHomens = 0;

                inteiro idade;
                literal sexo;
                real salario;

                faça {
                    escreva("Idade: ");
                    leia(idade)

                    se (idade < 0) {
                        pare;
                    }

                    escreva("Sexo (M/F): ");
                    leia(sexo)

                    escreva("Salário: ");
                    leia(salario)

                    somaIdades += idade;
                    qtdPessoas++;

                    se (sexo = M) {
                        somaSalariosHomens += salario;
                        qtdHomens++;
                    }

                    se (sexo = F &e salario < 600) {
                        mulheresSalarioBaixo++;
                    }

                    escreva();

                } enquanto (true);

                se (qtdPessoas == 0) {
                    escreva("\nNenhum dado válido foi inserido.");
                } senao {
                    double mediaIdades = somaIdades / qtdPessoas;

                    escreva("\nRESULTADOS:");
                    escreva("a) Média de idade do grupo: " + mediaIdades);

                    se (qtdHomens > 0) {
                        real mediaSalariosHomens = somaSalariosHomens / qtdHomens;
                        escreva("b) Média dos salários dos homens: " + mediaSalariosHomens);
                    } senao {
                        escreva("b) Nenhum homem informado.");
                    }
                    escreva("c) Mulheres com salário < R$600,00: " + mulheresSalarioBaixo);
            fim
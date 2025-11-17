algoritmo Exercicio6
        inicio
            inteiro qtdHomens = 0, qtdMulheres = 0;
            real somaHomens = 0, somaMulheres = 0;

            escreva("Digite o sexo (M/F). Digite X para encerrar.");

            enquanto (verdadeiro) {
                escreva("Sexo: ");
                literal sexo;
                leia(sexo)

                se (sexo = X){
                    pare;
                }

                escreva("Altura: ");
                leia(altura);

                se (sexo.equals("M")) {
                    qtdHomens++;
                    somaHomens += altura;
                } senao se (sexo= F) {
                    qtdMulheres++;
                    somaMulheres += altura;
                } senao {
                    escreva("Sexo inválido! Digite apenas M, F ou X.");
                }
            }

            escreva("\n=== RESULTADOS ===");

            se (qtdHomens > 0) {
                escreva("Altura média dos homens: " + (somaHomens / qtdHomens));
            } senao {
                escreva("Nenhum homem registrado.");
            }

            se (qtdMulheres > 0) {
                escreva("Altura média das mulheres: " + (somaMulheres / qtdMulheres));
            } senao {
                escreva("Nenhuma mulher registrada.");
            }
        fim
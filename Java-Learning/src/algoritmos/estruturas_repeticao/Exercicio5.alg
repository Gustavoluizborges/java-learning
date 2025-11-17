algoritmo Exercicio5
    inteiro valor, positivos, negativos, menor;
        inicio
            literal menu;
            positivos = 0;
            negativos = 0;

            enquanto (verdadeiro){
                escreva("Digite um valor: \nDigite [S] para SAIR" );
                leia(valor)
                leia(menu)
                    se(valor > 0){
                        positivos++;
                    }senao se(valor < 0){
                        negativos++;
                    }senao se(menu = "s"{
                        pare;
                    }senao{
                        escreva("Dígito inválido!");
                    }
            }
            escreva("Total de negativos: " + negativos + "\n Total de positivos: " + positivos);
        fim
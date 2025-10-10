algoritmo Exercicio4
    inteiro menu
    inicio
        escreva("1 - Hambúrguer (R$ 10,00)\n2 - Cachorro quente (R$ 7,00)\nPolenta Frita (R$ 5,00) ");
        leia(menu);

        escolha(menu){
            caso 1:
                escreva("Opção selecionada: Hambúrguer\nValor: R$ 10,00")
                pare
            caso 2:
                escreva("Opção selecionada: Cachorro quente\nValor: R$ 7,00")
                pare
            caso 3:
                escreva("Opção selecionada: Polenta Frita\nValor: R$ 5,00")
                pare
            padrao:
                escreva("Opção inválida!")
        }
    fim
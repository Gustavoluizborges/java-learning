algoritmo Exercicio1
    inteiro menu
    real salario, salarioFinal
        inicio
            escreva("Qual o seu cargo")
            escreva("[1] Escrituário\n [2] Secretário\n [3] Caixa\n [4] Gerente\n [5] Diretor\n")
            leia(menu)
            escreva("Digite seu salário: ")
            leia(salario)

            escolha(menu){
                caso 1:
                    salarioFinal * 0.5
                    escreva("O seu salário atual com aumento é: R$ " + salarioFinal)
                    pare
                caso 2:
                    salarioFinal * 0.35
                    escreva("O seu salário atual com aumento é: R$ " + salarioFinal)
                    pare
                caso 3:
                    salarioFinal * 0.2
                    escreva("O seu salário atual com aumento é: R$ " + salarioFinal)
                    pare
               caso 4:
                    salarioFinal * 0.1
                    escreva("O seu salário atual com aumento é: R$ " + salarioFinal)
                    pare
               caso 5:
                    escreva("O seu salário não receberá aumentos!")
                    pare
               padrao:
                    escreva("Opção inválida...")
            }
        fim
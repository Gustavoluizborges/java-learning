algoritmo Exercicio5
    inteiro retorno, menu
        inicio
            escreva("Qual será o seu destino?  ")
            escreva("[1] Região Norte\n [2] Região Nordeste\n [3] Região Centro-Oeste\n [4] Região Sul")
            leia(menu)
            escreva("A viagem incluí retorno? [1] Sim [2] Não")
            leia(retorno)

            escolha(menu){
                caso 1:
                    se(retorno == 1){
                        escreva("O valor da sua passagem é de R$ 900,00")
                    }senao{
                        escreva("O valor da sua passagem é de R$ 500,00")
                    }
                    pare
                caso 2:
                    se(retorno == 1){
                        escreva("O valor da sua passagem é de R$ 650,00")
                    }senao{
                        escreva("O valor da sua passagem é de R$ 350,00")
                    }
                    pare
                caso 3:
                    se(retorno == 1){
                        escreva("O valor da sua passagem é de R$ 600,00")
                    }senao{
                        escreva("O valor da sua passagem é de R$ 350,00")
                    }
                    pare
               caso 4:
                    se(retorno == 1){
                        escreva("O valor da sua passagem é de R$ 550,00")
                    }senao{
                        escreva("O valor da sua passagem é de R$ 600,00")
                    }
                    pare
               padrao:
                    escreva("Opção inválida...")
            }
        fim
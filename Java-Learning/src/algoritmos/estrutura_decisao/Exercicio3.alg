algoritmo Exercicio3
    real valorBolsa, tempoEstagio;
        inicio 
            escreva("Digite o valor da sua bolsa: ")
            leia(valorBolsa)
            escreva("Digite o seu tempo de estágio: ")
            leia(tempoEstagio)

            se(valorBolsa >= 750 e valorBolsa <= 950 e tempoEstagio >= 2){
                escreva("Participará do treinamento")
            }senao{
                escreva("Inválido para treinamento")
            }
        fim
algoritmo Exercicio2
    literal turno
    real totalHoras
        inicio
            escreva("Digite seu turno -> N - Noturno \n D -> Diurno")
            leia(turno)
            escreva("Digite a quantidade de horas trabalhadas: ")
            leia(totalHoras)

            se(turno == "N" && totalHoras != 0){
                totalHoras * 45
            }senao{
                totalHoras * 37.50
            }

            escreva("O total das suas horas trabalhadas é: ")
        fim
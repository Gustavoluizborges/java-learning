algoritmo Exercicio3
    literal operador
    real numero1, numero2, resultado
        inicio
            escreva("Qual é a operação desejada? ")
            escreva("[ + ]\n [ - ] \n [ * ] \n [ / ]")
            leia(operador)
            escreva("Digite o primeiro número: ")
            leia(numero1)
            escreva("Digite o segundo número: ")
            leia(numero2)

            escolha(operador){
                caso "+":
                    resultado = numero1 + numero2
                    escreva("O resultado da soma é: " + resultado)
                    pare
                caso "-":
                    resultado = numero1 - numero2
                    escreva("O resultado da subtração é: " + resultado)
                    pare
                caso "*":
                    resultado = numero1 * numero2
                    escreva("O resultado da multiplicação é: " + resultado)
                    pare
               caso "/":
                    resultado = numero1 / numero2
                    escreva("O resultado da divisão é: " + resultado)
                    pare
               padrao:
                    escreva("Opção inválida...")
            }
        fim
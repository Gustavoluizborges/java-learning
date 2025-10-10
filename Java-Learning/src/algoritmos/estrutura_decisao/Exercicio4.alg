algoritmo Exercicio4
    real delta, x1, x2, A, B
    inicio
        escreva("Digite o valor de delta: ")
        leia(delta)
        escreva("Digite o valor de A: ")
        leia(A)
        escreva("Digite o valor de B: ")
         leia(B)

        se(delta <= 0){
            escreva("Não serão calculadas as raízes")
        }senao{
            x1 = (-B + raiz(delta) / 2 * A)
            x2 = (-B - raiz(delta) / 2 * A)
            escreva("O valor de x1 é: " + x1 + " e o valor de x2 é: " + x2)
        }
    fim
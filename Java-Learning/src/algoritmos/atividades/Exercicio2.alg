algoritmo Exercicio2
    real salarioCliente, quantidadePendencias
    inicio
        escreva("Digite seu salário: ");
        leia(salarioCliente);
        escreva("Número de pendências: ");
        leia(quantidadePendencias);

        se (salarioCliente > 2500 e quantidadePendencias < 2){
            escreva("Empréstimo aprovado")
        }senao{
            escreva("Empréstimo não aprovado")
        }
    fim
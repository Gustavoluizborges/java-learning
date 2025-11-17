algoritmo Exercicio3
    inicio
        real calcularParcela(real valorCompra, int parcelas) {
                real valorComJuros = valorCompra * 1.05;
                return valorComJuros / parcelas;
            }

                escreva("Digite o valor da compra: ");
                real valorCompra
                leia(valorCompra)
        
                escreva("Digite a quantidade de parcelas: ");
                inteiro parcelas
                leia(parcelas)
        
                real valorParcela = calcularParcela(valorCompra, parcelas);
                escreva("Valor de cada parcela: R$ " + valorParcela);
    fim
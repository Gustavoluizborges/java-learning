algoritmo Exercicio7
    inicio
                final real PRECO_TELHEIRO = 1.05;
                final real PRECO_QUADRADO = 0.51;
        
                escreva("Digite a quantidade de pregos telheiro vendidos: ");
                inteiro qtdTelheiro
                leia(qtdTelheiro)
        
                escreva("Digite a quantidade de pregos quadrado vendidos: ");
                inteiro qtdQuadrado
                leia(qtdQuadrado)
        
                real totalTelheiro = qtdTelheiro * PRECO_TELHEIRO;
                real totalQuadrado = qtdQuadrado * PRECO_QUADRADO;
                real totalArrecadado = totalTelheiro + totalQuadrado;
        
                real comissao = totalArrecadado * 0.10;
        
                escreva("Total arrecadado: R$ " + totalArrecadado);
                escreva("Valor da comissão (10%): R$ " + comissao);
    fim
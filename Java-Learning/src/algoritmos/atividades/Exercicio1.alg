algoritmo Exercicio1
    inteiro consumoMedio, distaciaPercorrida, quantidadeLitros
    inicio
        escreva("Digite a distância percorrida (em kilômetros): ");
        leia(distaciaPercorrida);
        escreva("Digite a quantidade de combustível consumida (em litros): ");
        leia(quantidadeLitros);

        consumoMedio = distaciaPercorrida / quantidadeLitros;

        escreva("Consumo médio do veículo: " + consumoMedio);
    fim
algoritmo Exercicio1
    inicio
        real calcularConsumo(real kmInicial, real kmFinal, real litros, real precoLitro) {
                real distancia = kmFinal - kmInicial;
                real consumoMedio = distancia / litros;
                real valorGasto = litros * precoLitro;

                escreva("Distância percorrida: " + distancia + " km");
                escreva("Consumo médio: " + consumoMedio + " km/l");
                escreva("Valor gasto: R$ " + valorGasto);
            }

                escreva("Digite a quilometragem inicial: ");
                real kmInicial
                leia(kmInicial)

                escreva("Digite a quilometragem final: ");
                real kmFinal
                leia(kmFinal)

                escreva("Digite a quantidade de litros gastos: ");
                real litros
                leia(litros)

                escreva("Digite o preço do litro: ");
                real precoLitro
                leia(precoLitro)

                calcularConsumo(kmInicial, kmFinal, litros, precoLitro);
    fim
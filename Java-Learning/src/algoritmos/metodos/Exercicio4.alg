algoritmo Exercicio4
    inicio
            real getDelta(real a, real b, real c) {
                retorna b * b - 4 * a * c;
            }
        
            real getX1(real a, real b, real c) {
                real delta = getDelta(a, b, c);
                retorna (-b + Math.sqrt(delta)) / (2 * a);
            }
        
            real getX2(real a, real b, real c) {
                real delta = getDelta(a, b, c);
                retorna (-b - Math.sqrt(delta)) / (2 * a);
            }

                escreva("Digite o coeficiente a: ");
                real a
                leia(a)
        
                escreva("Digite o coeficiente b: ");
                real b
                leia(b)
        
                escreva("Digite o coeficiente c: ");
                real c
                leia(c)
        
                real delta = getDelta(a, b, c);
        
                se (delta < 0) {
                    escreva("A equação não possui raízes reais.");
                } senao {
                    real x1 = getX1(a, b, c);
                    real x2 = getX2(a, b, c);
                    escreva("Raiz x1: " + x1);
                    escreva("Raiz x2: " + x2);
                }
    fim
package br.ulbra.exer9Circulo;

import java.text.DecimalFormat;

/*
 * Faça um algoritmo que receba o valor do raio de um círculo qualquer.
 * Calcule o perímetro do círculo (P = 2*3.14*raio) ,a Área do círculo
 * (A = 3.14 * (raio * raio) e o Diâmetro do círculo (D = 2 * raio).
 * Mostre os resultados. Desenvolva o código usando o NetBeans conforme mostrado
 * em sala de aula nos exemplos
 */

public class Main {
    static void main() {
        Circulo cir = new Circulo(47.2);
        DecimalFormat df = new DecimalFormat("0.00");
        double raio = cir.getRaio();
        double perimetro, area, diametro;

        perimetro = 2 * 3.14 * raio;
        area = 3.14 * (raio * raio);
        diametro = 2 * raio;

        System.out.println("Perimetro: " + df.format(perimetro)
                + "\nArea: " + df.format(area) + "\nDiametro: " + df.format(diametro));
    }
}

package br.ulbra.exer11Vendedor;

import java.util.Scanner;

/*
 * Crie uma classe para representar um jogador de futebol, com os atributos
 * nome, posição, data de nascimento, nacionalidade, altura e peso. Crie os
 * métodos públicos necessários para sets e gets e também um método para
 * imprimir todos os dados do jogador. Crie um método para calcular a idade
 * do jogador e outro método para mostrar quanto tempo falta para o jogador se
 * aposentar. Para isso, considere que os jogadores da posição de defesa se
 * aposentam em média aos 40 anos, os jogadores de meio-campo aos 38 e os
 * atacantes aos 35.
 */

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vendedor v = new Vendedor();


        System.out.println("Qual seu nome?");
        v.setNome(sc.nextLine());


        System.out.println("Qual sua meta em R$? ");
        v.setMeta(sc.nextDouble());
        sc.nextLine();


        System.out.println("Qual o total de vendas em R$? ");
        v.setTotalVendas(sc.nextDouble());
        sc.nextLine();


        v.calcularComissao(v.getTotalVendas());
        System.out.println(v);
    }
}

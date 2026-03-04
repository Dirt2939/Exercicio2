package br.ulbra.exer10Jogador;

import java.util.Scanner;

/*
 * Crie um projeto onde o usuário informe o nome do vendedor,
 * a sua meta e o total vendido. Após isso, o programa deve calcular a comissão
 * do vendedor, e em seguida exibir os dados do vendedor (seu nome e sua meta)
 *  e apresentar o valor que receberá de comissão.
 */

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Jogador jogador = new Jogador();

        System.out.print("Nome: ");
        jogador.setNome(sc.nextLine());

        System.out.print("Posição (defesa, meio-campo, atacante): ");
        jogador.setPosicao(sc.nextLine());

        System.out.print("Ano de nascimento: ");
        jogador.setAnoNascimento(sc.nextInt());
        sc.nextLine();

        System.out.print("Nacionalidade: ");
        jogador.setNacionalidade(sc.nextLine());

        System.out.print("Altura (ex: 1.80): ");
        jogador.setAltura(sc.nextDouble());

        System.out.print("Peso (kg): ");
        jogador.setPeso(sc.nextDouble());

        System.out.println();
        System.out.println(jogador);

        sc.close();

    }
}
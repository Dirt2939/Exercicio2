package br.ulbra.exer8Circulo;

/*
 * Jorge precisa criar uma classe para CONTROLAR ESTOQUE,
 * crie uma classe exemplo para ele (codifique e crie um diagrama de classes)
 * nesta classe defina: Nome da classe, 3 atributos (pense nos possíveis nomes
 * de atributos para esta classe), um método construtor e um método para imprimir
 * na tela as informações dos atributos.
 */

public class Main {
    static void main() {
        Estoque e = new Estoque();
        e.setNome("Maca");
        e.setPreco(1.99);
        e.setQuantidade(200);

        e.removerEstoque(2, e.getQuantidade());
        e.removerEstoque(300, e.getQuantidade());
        e.adicionarEstoque(2, e.getQuantidade() );

        System.out.println(e);
    }
}

package br.ulbra.exer8Circulo;

public class Estoque {
    private String nome;
    private int quantidade;
    private double preco;

    public Estoque() {
    }

    public Estoque(String nome, int quantidade, double preco) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s \nQuantidade: %d \nPreco: R$ %f"
                ,nome,quantidade,preco);
    }

    public void adicionarEstoque(int qtdAdicionar, int qtdEstoque) {
        qtdEstoque += qtdAdicionar;
        System.out.println("\nQuantidade adicionada com sucesso!");
    }

    public void removerEstoque(int qtdRemover, int qtdEstoque) {
        if (qtdRemover > qtdEstoque) {
            qtdEstoque -= qtdRemover;
            System.out.println("\nQuantidade removida com sucesso!");
        } else {
            System.err.println("[ERRO] Remocao excede quantidade em estoque");
        }
    }

    public void calcularPrecoTotal(int qtd, double preco) {
        System.out.println("Valor total: R$ "+qtd * preco);
    }

}

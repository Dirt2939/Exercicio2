package br.ulbra.exer10Jogador;

public class Jogador {
    private String nome;
    private String posicao;
    private int anoNascimento;
    private String nacionalidade;
    private double altura;
    private double peso;

    public Jogador() {
    }

    public Jogador(String nome, String posicao, int anoNascimento,
                   String nacionalidade, double altura, double peso) {
        this.nome = nome;
        this.posicao = posicao.toLowerCase();
        this.anoNascimento = anoNascimento;
        this.nacionalidade = nacionalidade;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao.toLowerCase();
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int calcularIdade() {
        return 2026 - anoNascimento;
    }

    public int calcularTempoParaAposentadoria() {

        int idadeAtual = calcularIdade();
        int idadeAposentadoria;

        switch (posicao) {
            case "defesa":
                idadeAposentadoria = 40;
                break;
            case "meio-campo":
                idadeAposentadoria = 38;
                break;
            case "atacante":
                idadeAposentadoria = 35;
                break;
            default:
                idadeAposentadoria = 46;
        }

        return idadeAposentadoria - idadeAtual;
    }

    @Override
    public String toString() {

        int idade = calcularIdade();
        int tempoRestante = calcularTempoParaAposentadoria();

        String situacao;

        if (tempoRestante > 0) {
            situacao = tempoRestante + " anos para se aposentar";
        } else if (tempoRestante == 0) {
            situacao = "Aposenta-se em 2026";
        } else {
            situacao = "Já deveria estar aposentado";
        }

        return String.format(
                "Nome: %s\nPosição: %s\nAno de Nascimento: %d\n" +
                        "Nacionalidade: %s\nAltura: %.2f m\nPeso: " +
                        "%.2f kg\nIdade: %d anos\nSituação: %s",
                nome, posicao, anoNascimento, nacionalidade, altura,
                peso, idade, situacao
        );
    }
}
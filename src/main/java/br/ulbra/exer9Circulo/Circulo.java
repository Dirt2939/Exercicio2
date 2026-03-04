package br.ulbra.exer9Circulo;

public class Circulo {
    private double raio;

    public Circulo(){
    }

    public Circulo(double raio) {
        this.raio = raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void calcularPerimetro() {
        double perimetro = 2 * 3.14 * raio;
        System.out.println("Perímetro: " + perimetro);
    }

    public void calcularArea() {
        double area = 3.14 * (raio * raio);
        System.out.println("Área: " + area);
    }

    public void calcularDiametro() {
        double diametro = 2 * raio;
        System.out.println("Diâmetro: " + diametro);
    }

}

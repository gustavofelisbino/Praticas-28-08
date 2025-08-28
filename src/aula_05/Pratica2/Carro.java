package aula_05.Pratica2;

public class Carro {
    private String modelo;

    private Motor motor;

    public Carro(String modelo, Motor motor) {
        this.modelo = modelo;
        this.motor = motor;
    }

    public void ligar() {
        this.motor.ligar();
        System.out.println("Ligando o carro " + this.modelo);
    }

    public void desligar() {
        this.motor.desligar();
        System.out.println("Desligando o carro " + this.modelo);
    }
}

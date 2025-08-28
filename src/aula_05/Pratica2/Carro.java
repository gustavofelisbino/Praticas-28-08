package aula_05.Pratica2;

public class Carro {
    protected Motor motor;

    public Carro() {
        this.motor = new Motor();
    }

    public void dirigir() {
        this.motor.ligar();
        System.out.println("Dirigindo o carro");
    }
}

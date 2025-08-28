package aula_05.Pratica2;

public class Main {

    public static void main(String[] args) {
        Motor motor = new Motor(10000, "Gasolina");
        Carro carro = new Carro("Fiat Uno", motor);

        carro.ligar();
        carro.desligar();
    }
}

package aula_05.Pratica1;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fiat Uno", 2022, 4);
        Moto moto = new Moto("Yamaha", 2022, true);

        carro.ligar();
        moto.ligar();

        carro.abrirPortas();
        moto.empinar();

    }
}

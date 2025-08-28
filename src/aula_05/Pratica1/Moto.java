package aula_05.Pratica1;

public class Moto extends Veiculo {
    protected boolean temBagageiro;

    public Moto(String modelo, int ano, boolean temBagageiro) {
        super(modelo, ano);
        this.temBagageiro = temBagageiro;
    }

    public void empinar() {
        System.out.println("A moto " + this.modelo + " esta empinando");
    }

    public boolean temBagageiro() {
        return temBagageiro;
    }
}

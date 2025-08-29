package aula_05.Pratica3;

public class Vendedor extends Funcionario{
    public Vendedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus(){
        System.out.println("Calculando bonus " + this.salario * 0.1);
    }
}

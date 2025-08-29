package aula_05.Pratica3;

public class Gerente extends Funcionario{

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus(){
        System.out.println("Calculando bonus " + this.salario * 0.2);
    }

}

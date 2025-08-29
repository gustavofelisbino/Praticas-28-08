package aula_05.Pratica3;

public class Funcionario {
    protected  String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void calcularBonus(){
        System.out.println("Calculando bonus " + this.salario * 0.05);
    }
}

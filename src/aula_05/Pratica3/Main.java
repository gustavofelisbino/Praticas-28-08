package aula_05.Pratica3;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Gustavo", 2500);
        Gerente gerente = new Gerente("Lucas", 5000);
        Vendedor vendedor = new Vendedor("Luiz", 7000);

        funcionario.calcularBonus();
        gerente.calcularBonus();
        vendedor.calcularBonus();
    }
}

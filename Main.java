package Exercicio_6;
public class Main {
    public static void main(String[] args) {
        Funcionario f = new Funcionario();
        f.nome = "João";
        f.salario = 2000;
        f.departamento = "TI";
        f.aumentarSalario(10);
        System.out.println("Novo salário de " + f.nome + ": " + f.salario);
   }
}
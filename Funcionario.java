package Exercicio_6;
public class Funcionario {
    
    String nome;
    double salario;
    String departamento;
    
    void aumentarSalario(double percentual) {
        // exemplo: percentual = 10 -> aumenta 10%
        if (percentual > 0) {
            salario += salario * (percentual / 100.0);
        }
    }
}
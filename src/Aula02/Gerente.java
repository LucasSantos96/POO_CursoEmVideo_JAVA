package Aula02;

public class Gerente extends Funcionario{
    public Gerente(String nome, String email, double salarioBase){
        super(nome, email, salarioBase);
    }
    @Override
    public double calcularSalarioTotal(){
        // Implementação: Salário Base + 15% de comissão
        return this.salarioBase * 1.12;
    }
}

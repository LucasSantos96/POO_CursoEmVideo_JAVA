package Aula02;

public class Desenvolvedor extends Funcionario{
    public Desenvolvedor(String nome, String email, double salarioBase){
        super(nome, email, salarioBase);
    }
    @Override
    public double calcularSalarioTotal(){
        // Implementação: Salário Base + Bônus Fixo
        return this.salarioBase + 2000.00;
    }
}

package Aula02;

public abstract class Funcionario{
    protected String nome;
    protected String email;
    protected double salarioBase; //valor inicial do salário

    public Funcionario(String nome, String email, double salarioBase){
        this.nome = nome;
        this.email = email;
        this.salarioBase = salarioBase;

    }
    //metodo concreto (comportamento comum)
    public void imprimirInformacoes(){
        System.out.println("Nome: " + this.nome + "\n Email: " + this.email);
    }

    //metodo abstrato
    // A implementação é obrigatória. Cada subclasse deve dizer
    // COMO o salário final será calculado.

    public abstract double calcularSalarioTotal();
}

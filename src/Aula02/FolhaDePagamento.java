package Aula02;

public class FolhaDePagamento {
    public static void main(String[] args){
        Desenvolvedor dev = new Desenvolvedor("Lucas","Lucas@email.com",6000.00);
        Gerente ger = new Gerente("Paulo","paulo@teste.com",5000.00);

        //
        double salarioDev = dev.calcularSalarioTotal();
        double salarioGer = ger.calcularSalarioTotal();

        System.out.println("Salário do Desenvolvedor: " + salarioDev);
        System.out.println("Salário do Gerente: " + salarioGer);
    }
}


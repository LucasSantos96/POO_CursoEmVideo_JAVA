package Aula005;

public class Aula05 {
    public static void main(String[] args) {

    ContaBanco p1 = new ContaBanco();
    p1.setDono("Lucas");
    p1.setNumConta(111);
   // p1.abrirConta("cc");
   // p1.pagarMensal();
   // p1.depositar(100);
    p1.sacar(100);
    p1.fecharConta();
    p1.stadoAtual();

    ContaBanco p2 = new ContaBanco();
    p2.setDono("Lara");
    p2.setNumConta(222);
    p2.abrirConta("cp");
    p2.depositar(437);
    p2.pagarMensal();
    p2.sacar(200);
    p2.stadoAtual();

    }
}

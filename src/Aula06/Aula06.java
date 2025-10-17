package Aula06;

public class Aula06 {
    public static void main(String[] args) {
        //encapsulamento
        Controle c1 = new Controle();
        c1.ligar();
        c1.play();
        //c1.maisVolume();
       // c1.ligarMudo();
        c1.menosVolume();
        c1.abrirMenu();

        c1.fecharMenu();
    }

}

package Aula02;

import java.sql.SQLOutput;

public class Aula02 {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();


        c1.modelo = "Bic";
        c1.cor = "Azul";
        c1.ponta = 0.5f;
        c1.carga = 80;
        c1.tampar();
        c1.status();
        c1.rabsicar();


        Caneta c2 = new Caneta();
        c2.modelo = "Compactor";
        c2.cor = "Preta";
        c2.ponta = 0.7f;
        c2.carga = 20;
        c2.destampar();
        c2.status();
        c2.rabsicar();
    }

}


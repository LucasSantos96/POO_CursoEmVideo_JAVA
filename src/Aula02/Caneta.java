package Aula02;

public class Caneta {
    //atributos
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;

    void status() {
        String isTampada = (this.tampada) ? "Sim" : "Não";

        System.out.println(" Modelo: " + this.modelo + "\n Cor: " + this.cor + "\n Carga: " + this.carga + "% \n está tampada? " + isTampada + "\n");

    }

    //metodos
    void rabsicar(){

    }
    void tampar() {

    }
    void destampar() {

    }
}

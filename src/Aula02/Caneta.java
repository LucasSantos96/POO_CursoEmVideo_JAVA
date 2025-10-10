package Aula02;

public class Caneta {
    //atributos
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;

    void status() {


        System.out.println(" Modelo: " + this.modelo + "\n Cor: " + this.cor + "\n Carga: " + this.carga + "%");

    }
    //metodos
    void rabsicar(){
        if(this.tampada) {
            System.out.println("A caneta está tampada, tire a tampa para rabiscar");
        }else {
            System.out.println("Estou rabiscando");
        }

    }
    void tampar() {
       this.tampada = true;

    }
    void destampar() {
        this.tampada = false;
    }
}

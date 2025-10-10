package Aula03;

public class Caneta {
    //atributos
    public String modelo;
    public String cor;
    private float ponta;
    protected int carga;
    private boolean tampada;

    public void status() {
        System.out.println(" Modelo: " + this.modelo + "\n Cor: " + this.cor + "\n Carga: " + this.carga + "%" +  "\n está tampada? " + (this.tampada ? "Sim" : "Não") );
    }
    //metodos
    public void rabsicar(){
        if(this.tampada) {
            System.out.println(" A caneta está tampada, tire a tampa para rabiscar");
        }else {
            System.out.println(" Estou rabiscando");
        }

    }
    protected void tampar() {
       this.tampada = true;

    }
    protected void destampar() {

        this.tampada = false;
    }
}

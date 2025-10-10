package Aula02;

public class Gato extends  Animal{
    public Gato(String nome) {
    super(nome);   // Construtor da classe Animal
    }
    @Override // Sobrescrita do método emitirSom()
    public void emitirSom() {
        System.out.println("Miau!");//implementação do Gato
    }

}

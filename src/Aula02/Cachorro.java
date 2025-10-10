package Aula02;

public class Cachorro extends Animal{
    public Cachorro(String nome){
        super(nome); //chama o construtor da classe animal
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au"); //implementação do cachorro
    }
}



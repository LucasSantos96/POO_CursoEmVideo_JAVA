package Aula02;

public class TesteZoologico {
    public static void main(String[] args){

       // Animal meuAnimal = new Animal("rex");//retorna erro pois não pode ser instanciada por ser abstrata

        Cachorro toto = new Cachorro("Toto");
        toto.emitirSom();
        toto.comer();

        Gato lufa = new Gato("Lufa");
        lufa.emitirSom();
        lufa.comer();
    }
}

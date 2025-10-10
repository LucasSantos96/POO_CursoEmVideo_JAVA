package Aula02;

public abstract class Animal {
    //atributo normal que todos os animais terão
    private String nome;

    public Animal(String nome){
        this.nome = nome;
    }
    //metodo padrão todos herdam e usam
    public void comer(){
        System.out.println(this.nome + " está comendo");
    }

    //Metodo abstrato
    // Ele não tem corpo (sem chaves {}). Ele define que 'todo animal DEVE emitir um som',
    // mas não diz qual som. Isso é deixado para as classes filhas.
    public  abstract void emitirSom();
}


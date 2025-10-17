package Aula06;
//encapsulamento


public class Controle implements Controlador{
 private int volume;
 private boolean ligado;
 private boolean tocando;
//sobrescrever os métodos da interface
    @Override
    public void ligar() {
        setLigado(true);
    }
    @Override
    public void desligar() {
        setLigado(false);
    }
    @Override
    public void abrirMenu(){
        if(getLigado()){
            System.out.println("Está ligado " + (getLigado()? "Sim" : "Não") );
            System.out.println("Está tocando " + (getTocando()? "Sim" : "Não") );
            System.out.print("Volume: " + getVolume());
            for(int i = 0; i <= getVolume(); i += 10){
                System.out.print("|");
            }
        }else{
            System.out.println("Está desligado");
        }
    }
    @Override
    public void fecharMenu(){
        System.out.println("Fechando menu...");
    }
    @Override
    public void maisVolume(){
        if(getLigado()){
            setVolume(getVolume() + 5);
        }else{
            System.out.println("Televisão desligada");
        }
    }
    @Override
    public void menosVolume(){
        if(getLigado()){
            setVolume(getVolume() - 5 );
        }else{
            System.out.println("Televisão desligada");
        }
    }
    @Override
    public void ligarMudo(){
        if(getLigado() && getVolume() > 0){
            setVolume(0);
        }else{
            System.out.println("Televisão desligada");
        }
    }
    @Override
    public void desligarMudo(){
        if(getLigado() && getVolume() == 0 ){
          setVolume(getVolume() + 10);
        }else {
            System.out.println("Televisão desligada");
        }
    }
    @Override
    public void play(){
        if(getLigado() && !getTocando()){
        setTocando(true);
    }
    else { System.out.println("Não consigo reproduzir");}
    }
    @Override
    public void pause(){
        if(getLigado() && getTocando()) {
            setTocando(false);
        }
    }

    //construtor
    public Controle() {
        this.volume = 50;
        this.ligado = false;
        this.tocando = false;
    }

    //getters e setters
    private boolean getTocando() {
        return tocando;
    }

    private void setTocando(boolean tocando) {
        this.tocando = tocando;
    }

    private boolean getLigado() {
        return ligado;
    }

    private void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    private int getVolume() {
        return volume;
    }

    private void setVolume(int volume) {
        this.volume = volume;
    }
}

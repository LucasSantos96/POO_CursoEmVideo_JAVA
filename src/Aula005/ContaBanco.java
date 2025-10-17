package Aula005;

public class ContaBanco {

        //atributos
        public int numConta;
        protected String tipo;
        private String dono;
        private float saldo;
        private boolean status;


        public void stadoAtual(){
            System.out.println("Conta: " + this.getNumConta());
            System.out.println("Tipo: " + (this.getTipo().equals("cc") ? "Conta Corrente" : "Conta Poupança"));
            System.out.println("Dono: " + this.getDono());
            System.out.println("Saldo: " + this.getSaldo());
            System.out.println("Status: " + (this.isStatus()? "Ativa": "Inativa"));
            System.out.println("----------------------------------------");
        }

        public ContaBanco() {
            this.saldo = 0;
            this.status = false;
        }

        public int getNumConta() {
            return numConta;
        }

        public void setNumConta(int numConta) {
            this.numConta = numConta;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
        }

        public String getDono() {
            return dono;
        }

        public void setDono(String dono) {
            this.dono = dono;
        }

        public float getSaldo() {
            return saldo;
        }

        public void setSaldo(float saldo) {
            this.saldo = saldo;
        }

        public boolean isStatus() {
            return status;
        }

        public void setStatus(boolean status) {
            this.status = status;
        }

        public void abrirConta(String t ){
            setTipo(t);
            setStatus(true);
            if(t == "cc"){
                setSaldo(50);
            }if(t == "cp"){
                setSaldo(100);
            }else{
                System.out.println("Tipo de conta inválido");
            }
            System.out.println("Conta aberta com sucesso!");
        }
        public void fecharConta(){
            if(getSaldo() > 0){
                System.out.println("Conta com dinheiro, não pode ser fechada");
            }else if (getSaldo() < 0) {
                System.out.println("Conta em débito");
            }else{
                setStatus(false);
                System.out.println("Conta fechada");
            }
        }
        public void depositar(float v){
            if(isStatus()){
                setSaldo(getSaldo() +v);
            }else{
                System.out.println("Impossível depositar");
            }
        }
        public void sacar(float v){
            if(isStatus()){
                if(getSaldo() >= v){
                    setSaldo(getSaldo() -v);
                }else {
                    System.out.println("Saldo insuficiente");
                }
            }else {
                System.out.println("Impossível sacar");
            }
        }
        public void pagarMensal(){
            float v = 0;
            if(getTipo().equals("cc")){
                v = 10;
            } else if (getTipo().equals("cp")) {
                v = 20;
            }if (isStatus()){
              if(getSaldo() > v){
                  setSaldo(getSaldo() - v);
                  System.out.println("Mensalidade paga com sucesso R$:"+ v + " foram debitados." );
              } else {
                  System.out.println("Saldo insuficiente");
              }
            }else{
                System.out.println("Impossível pagar");
            }
        }
    }


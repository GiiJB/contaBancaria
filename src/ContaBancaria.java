public class ContaBancaria {
    private String titular;
    private double saldo = 0;
    private boolean contaAberta = false;

    public ContaBancaria(String nome) {
        this.titular = nome;
        abrirConta();
    }

    public String getNomeTitular(){
        return this.titular;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public String getEstadoConta(){
        if (!this.contaAberta){
            return "Conta fechada.";
        }
        else{
            return "Conta Aberta.";
        }
    }

    public void abrirConta(){
        this.contaAberta = true;
        System.out.println("Conta aberta com sucesso!");
    }

    public void fecharConta(){
        this.contaAberta = false;
        System.out.printf("\nConta encerrada.\nTitular: %s\nSaldo: %.2f\nEstado da conta: %s\n", getNomeTitular(), getSaldo(), getEstadoConta());
    }

    public void mostrarInfos(){
        System.out.printf("\nTitular: %s\nSaldo: %.2f\nEstado da conta: %s\n", getNomeTitular(), getSaldo(), getEstadoConta());
    }

    public void depositar(double valor){
        if(!contaAberta){
            System.out.println("Você não possui conta aberta");
        }
        else{
            if(valor < 0){
                System.out.println("Valor inválido para deposito.");
            }
            else{
                this.saldo += valor;
                System.out.printf("\nDepósito realizado com sucesso!\nTitular: %s\nSaldo: %.2f\n",getNomeTitular(), getSaldo());
            }
        }
    }

    public void sacar(double valor){
        if(!contaAberta){
            System.out.println("Você não possui conta aberta");
        }
        else{
            if(saldo < valor){
                System.out.println("Valor insuficiente para saque.");
            }
            else{
                this.saldo -= valor;
                System.out.printf("\nSaque realizado com sucesso!\nTitular: %s\nSaldo: %.2f\n",getNomeTitular(), getSaldo());
            }
        }
    }    
}
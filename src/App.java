public class App {
    public static void main(String[] args){
        ContaBancaria tit1 = new ContaBancaria("Giovanna");
        tit1.mostrarInfos();
        tit1.depositar(100);
        tit1.sacar(10);
        tit1.fecharConta();
    }
}
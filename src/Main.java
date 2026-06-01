import model.IPhone;

public class Main {

    public static void main(String[] args) {

        IPhone iphone = new IPhone();

        iphone.selecionarMusica("Numb - Linkin Park");
        iphone.tocar();

        iphone.ligar("11999999999");

        iphone.exibirPagina("Página Sei que Sei que la");
    }
}
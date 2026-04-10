import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("==== SISTEMA DE PAGAMENTO ====");
        System.out.println("Escolha o método de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Transferência");
        System.out.println("3 - Boleto");
        System.out.println("4 - Cartão de Crédito");
        System.out.println("5 - Cartão de Débito");
        System.out.println("6 - Apple PAy");

        int opcao = teclado.nextInt();

        System.out.print("Digite o valor: R$ ");
        double valor = teclado.nextDouble();

        pagamentoFactory factory = null;

        switch (opcao) {
            case 1:
                factory = new pixfactory();
                break;
            case 2:
                factory = new transferenciafactory();
                break;
            case 3:
                factory = new boletofactory();
                break;
            case 4:
                factory = new cartaocreditofactory();
                break;
            case 5:
                factory = new cartaodebitofactory();
                break;
            case 6:
                factory = new applepayfactory();
                break;
        }

        pagamento pagamento = factory.criarPagamento();
        pagamento.processarPagamento(valor);
    }
}
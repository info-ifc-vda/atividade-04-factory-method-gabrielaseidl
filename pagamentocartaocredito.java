public class pagamentocartaocredito implements pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado com CARTÃO CREDITO.");
    }
}


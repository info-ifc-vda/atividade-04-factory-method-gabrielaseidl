public class cartaocreditofactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentocartaocredito();
    }
}
public class pixfactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentopix();
    }
}

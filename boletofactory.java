public class boletofactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentoboleto();
    }
}
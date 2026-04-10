public class applepayfactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentoapplepay();
    }
}

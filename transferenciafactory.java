public class transferenciafactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentotransferencia();
    }
}

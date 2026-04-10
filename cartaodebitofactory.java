public class cartaodebitofactory extends pagamentoFactory {
    @Override
    public pagamento criarPagamento() {
        return new pagamentocartaodebito();
    }
}
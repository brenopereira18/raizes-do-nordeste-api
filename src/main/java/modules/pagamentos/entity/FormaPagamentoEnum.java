package modules.pagamentos.entity;

public enum FormaPagamentoEnum {
    PIX("Pix"),
    CARTAO("Cartão"),
    DINHEIRO("Dinheiro");

    private String formaPagamento;

    FormaPagamentoEnum(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }
}

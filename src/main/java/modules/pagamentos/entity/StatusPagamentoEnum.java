package modules.pagamentos.entity;

public enum StatusPagamentoEnum {
    PENDENTE("Pendente"),
    APROVADO("Aprovado"),
    RECUSADO("Recusado");

    private String statusPagamento;

    StatusPagamentoEnum(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public String getStatusPagamento() {
        return statusPagamento;
    }
}

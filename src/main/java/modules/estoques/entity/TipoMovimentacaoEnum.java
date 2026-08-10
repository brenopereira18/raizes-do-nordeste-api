package modules.estoques.entity;

public enum TipoMovimentacaoEnum {
    ENTRADA("Entrada"),
    SAIDA("Saida");

    private String tipoMovimentacao;

    TipoMovimentacaoEnum(String tipoMovimentacao) {
        this.tipoMovimentacao = tipoMovimentacao;
    }

    public String getTipoMovimentacao() {
        return tipoMovimentacao;
    }
}

package modules.campanhas.entity;

public enum TipoDescontoEnum {
    PERCENTUAL("Percentual"),
    VALOR_FIXO("Valor fixo");

    private String tipoDesconto;

    TipoDescontoEnum(String tipoDesconto) {
        this.tipoDesconto = tipoDesconto;
    }

    public String getTipoDesconto() {
        return tipoDesconto;
    }
}

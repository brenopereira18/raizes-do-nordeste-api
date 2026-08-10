package modules.unidades.entity;

public enum TipoUnidadeEnum {
    COMPLETA("Completa"),
    REDUZIDA("Reduzida");

    private String tipoUnidade;

    TipoUnidadeEnum(String tipoUnidade) {
        this.tipoUnidade = tipoUnidade;
    }

    public String getTipoUnidade() {
        return tipoUnidade;
    }
}

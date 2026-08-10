package modules.fidelidadePontos.entity;

public enum TipoPontosEnum {
    CREDITO("Crédito"),
    DEBITO("Débito");

    private String tipoPontos;

    TipoPontosEnum(String tipoPontos) {
        this.tipoPontos = tipoPontos;
    }

    public String getTipoPontos() {
        return tipoPontos;
    }
}

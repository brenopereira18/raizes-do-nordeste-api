package modules.pedidos.entity;

public enum StatusPedidoEnum {
    AGUARDANDO_PAGAMENTO("Aguardando pagamento"),
    CONFIRMADO("Confirmado"),
    EM_PREPARO("Em preparo"),
    PRONTO("Pronto"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado");

    private String statusPedido;

    StatusPedidoEnum(String statusPedido) {
        this.statusPedido = statusPedido;
    }

    public String getStatusPedido() {
        return statusPedido;
    }
}

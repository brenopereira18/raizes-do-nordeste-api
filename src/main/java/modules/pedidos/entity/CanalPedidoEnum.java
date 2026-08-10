package modules.pedidos.entity;

public enum CanalPedidoEnum {
    APP("App"),
    TOTEM("Totem"),
    BALCAO("Balcao"),
    PICKUP("Pickup"),
    WEB("Web");

    private String canalPedido;

    CanalPedidoEnum(String canalPedido) {
        this.canalPedido = canalPedido;
    }

    public String getCanalPedido() {
        return canalPedido;
    }
}

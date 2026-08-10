package modules.usuarios.entity;

public enum RoleEnum {
    CLIENTE("Cliente"),
    ATENDENTE("Atendente"),
    COZINHA("Cozinha"),
    GERENTE("Gerente"),
    ADMIN("Admin");

    private String role;

    RoleEnum(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}

package realEstate;

public class Tenant {
    private int tenantId;
    private String name;
    private String phone;

    public Tenant(int tenantId, String name, String phone) {
        this.tenantId = tenantId;
        this.name = name;
        this.phone = phone;
    }

    public int getTenantId() { return tenantId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "Tenant ID: " + tenantId + ", Name: " + name + ", Phone: " + phone;
    }
}
package realEstate;

public class MaintenanceRequest {
    private int requestId;
    private Unit unit;
    private Tenant tenant;
    private String issue;
    private String status;

    public MaintenanceRequest(int requestId, Unit unit, Tenant tenant, String issue) {
        this.requestId = requestId;
        this.unit = unit;
        this.tenant = tenant;
        this.issue = issue;
        this.status = "Pending";
    }

    public void resolve() { this.status = "Resolved"; }

    @Override
    public String toString() {
        return "Request ID: " + requestId + ", Unit: " + unit.getUnitId() +
               ", Tenant: " + tenant.getName() + ", Issue: " + issue +
               ", Status: " + status;
    }
}
package realEstate;

import java.time.LocalDate;

public class Lease {
    private int leaseId;
    private Unit unit;
    private Tenant tenant;
    private LocalDate startDate;
    private LocalDate endDate;
    private double rentAmount;
    private boolean active;

    public Lease(int leaseId, Unit unit, Tenant tenant, LocalDate startDate, LocalDate endDate, double rentAmount) {
        if (!unit.isVacant()) {
            throw new IllegalArgumentException("Unit already occupied! Cannot create lease.");
        }
        this.leaseId = leaseId;
        this.unit = unit;
        this.tenant = tenant;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentAmount = rentAmount;
        this.active = true;
        unit.setVacant(false); // updates unit status
    }

    public int getLeaseId() { return leaseId; }
    public Unit getUnit() { return unit; }
    public Tenant getTenant() { return tenant; }
    public double getRentAmount() { return rentAmount; }
    public boolean isActive() { return active; }

    public void terminateLease() {
        active = false;
        unit.setVacant(true);
    }

    @Override
    public String toString() {
        return "Lease ID: " + leaseId + ", Tenant: " + tenant.getName() +
               ", Unit: " + unit.getUnitId() + ", Rent: " + rentAmount +
               ", Active: " + active;
    }
}
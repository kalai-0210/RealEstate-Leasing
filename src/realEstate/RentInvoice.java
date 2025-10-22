package realEstate;

public class RentInvoice {
    private int invoiceId;
    private Lease lease;
    private double amount;
    private double penalty;
    private boolean paid;

    public RentInvoice(int invoiceId, Lease lease, boolean latePayment) {
        this.invoiceId = invoiceId;
        this.lease = lease;
        this.amount = lease.getRentAmount();
        this.penalty = latePayment ? lease.getRentAmount() * 0.05 : 0;
        this.paid = false;
    }

    public double getTotalAmount() { return amount + penalty; }
    public boolean isPaid() { return paid; }

    public void markAsPaid() { paid = true; }

    @Override
    public String toString() {
        return "Invoice ID: " + invoiceId + ", Lease ID: " + lease.getLeaseId() +
               ", Total: " + getTotalAmount() + ", Paid: " + paid;
    }
}
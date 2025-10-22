package realEstate;

public class Payment {
    private int paymentId;
    private RentInvoice invoice;
    private double amountPaid;

    public Payment(int paymentId, RentInvoice invoice, double amountPaid) {
        this.paymentId = paymentId;
        this.invoice = invoice;
        this.amountPaid = amountPaid;

        if (amountPaid >= invoice.getTotalAmount()) {
            invoice.markAsPaid();
        }
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId + ", Invoice ID: " + invoice +
               ", Amount Paid: " + amountPaid;
    }
}
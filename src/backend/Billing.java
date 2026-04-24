package backend;

public class Billing {
    private int billId;
    private String paymentMethod;
    private String status;
    private double total;
    private String billDate;

    public Billing(int billId, String paymentMethod, String status, double total, String billDate) {
        this.billId = billId;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.total = total;
        this.billDate = billDate;
    }

}

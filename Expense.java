
public class Expense {

    private final String memberName;
    private final double amount;
    private final String purpose;

    public Expense(String memberName, double amount, String purpose) {
        this.memberName = memberName;
        this.amount = amount;
        this.purpose = purpose;
    }

    public String getMemberName() {
        return memberName;
    }

    public double getAmount() {
        return amount;
    }

    public String getPurpose() {
        return purpose;
    }
}

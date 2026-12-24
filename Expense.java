public class Expense {

    private final String paidBy;
    private final double amount;
    private final String item;

    public Expense(String paidBy, double amount, String item) {
        if (paidBy == null || paidBy.trim().isEmpty()) {
            throw new IllegalArgumentException("Payer cannot be empty.");
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Item cannot be empty.");
        }

        this.paidBy = paidBy.trim();
        this.amount = amount;
        this.item = item.trim();
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public String getItem() {
        return item;
    }

    public void show() {
        System.out.printf("%s - Rs. %.2f (paid by %s)%n", item, amount, paidBy);
    }
}

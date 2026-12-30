
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MessBillSplitter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> members = new ArrayList<>();
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {

            System.out.println("\nMESS BILL SPLITTER");
            System.out.println("1. Add Member");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Balances");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter member name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else if (members.contains(name)) {
                        System.out.println("Member already exists.");
                    } else {
                        members.add(name);
                        System.out.println("Member added.");
                    }
                    break;

                case 2:
                    if (members.isEmpty()) {
                        System.out.println("Add members first.");
                        break;
                    }

                    System.out.println("Members: " + members);

                    System.out.print("Who paid? ");
                    String payer = sc.nextLine().trim();

                    if (!members.contains(payer)) {
                        System.out.println("Member not found.");
                        break;
                    }

                    System.out.print("Enter amount: ");
                    double amount;

                    try {
                        amount = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    if (!Double.isFinite(amount) || amount <= 0) {
                        System.out.println("Enter a valid positive amount.");
                        break;
                    }

                    System.out.print("Enter purpose: ");
                    String purpose = sc.nextLine().trim();

                    if (purpose.isEmpty()) {
                        System.out.println("Purpose cannot be empty.");
                        break;
                    }

                    expenses.add(new Expense(payer, amount, purpose));

                    System.out.println("Expense added.");
                    break;

                case 3:
                    if (members.isEmpty() || expenses.isEmpty()) {
                        System.out.println("Add members and expenses first.");
                        break;
                    }

                    HashMap<String, Double> balances = new HashMap<>();

                    double total = 0;

                    for (String member : members) {
                        balances.put(member, 0.0);
                    }

                    for (Expense e : expenses) {
                        total += e.getAmount();

                        double oldAmount = balances.get(e.getMemberName());

                        balances.put(e.getMemberName(),
                                oldAmount + e.getAmount());
                    }

                    double share = total / members.size();

                    ArrayList<String> debtors = new ArrayList<>();
                    ArrayList<String> creditors = new ArrayList<>();
                     System.out.println("");

                    System.out.printf("Total: Rs. %.2f%n", total);
                    System.out.printf("Per person: Rs. %.2f%n", share);

                    for (String member : members) {

                        double net = balances.get(member) - share;

                        balances.put(member, net);

                        if (net < -0.01) {
                            debtors.add(member);
                        } else if (net > 0.01) {
                            creditors.add(member);
                        } else {
                            System.out.println(member + " is settled.");
                        }
                    }

                    int i = 0;
                    int j = 0;

                    System.out.println("\nSETTLEMENT");

                    while (i < debtors.size() && j < creditors.size()) {

                        String debtor = debtors.get(i);
                        String creditor = creditors.get(j);

                        double owe = -balances.get(debtor);
                        double receive = balances.get(creditor);

                        double payment = Math.min(owe, receive);

                        System.out.printf("%s pays %s Rs. %.2f%n",
                                debtor, creditor, payment);

                        balances.put(debtor,
                                balances.get(debtor) + payment);

                        balances.put(creditor,
                                balances.get(creditor) - payment);

                        if (Math.abs(balances.get(debtor)) < 0.01) {
                            i++;
                        }

                        if (Math.abs(balances.get(creditor)) < 0.01) {
                            j++;
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Mess Bill Splitter");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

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
            System.out.println("------------------");
            System.out.println("1. Add member");
            System.out.println("2. Add expense");
            System.out.println("3. View expenses");
            System.out.println("4. Show balances");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine().trim();

                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                } else if (findMember(members, name) != null) {
                    System.out.println(name + " is already added.");
                } else {
                    members.add(name);
                    System.out.println("Added: " + name);
                }
            } else if (choice == 2) {
                if (members.isEmpty()) {
                    System.out.println("Add members first.");
                    continue;
                }

                System.out.println("Members: " + members);
                System.out.print("Who paid? ");
                String payer = findMember(members, sc.nextLine().trim());

                if (payer == null) {
                    System.out.println("Member not found.");
                    continue;
                }

                System.out.print("Amount (Rs.): ");
                double amount;
                try {
                    amount = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount.");
                    continue;
                }

                if (!Double.isFinite(amount) || amount <= 0) {
                    System.out.println("Amount must be a valid positive number.");
                    continue;
                }

                System.out.print("For what? ");
                String item = sc.nextLine().trim();

                if (item.isEmpty()) {
                    System.out.println("Please enter what it was for.");
                    continue;
                }

                expenses.add(new Expense(payer, amount, item));
                System.out.println("Expense saved.");
            } else if (choice == 3) {
                if (expenses.isEmpty()) {
                    System.out.println("No expenses yet.");
                    continue;
                }

                System.out.println("\nEXPENSES");
                System.out.println("--------");
                double total = 0;
                for (int i = 0; i < expenses.size(); i++) {
                    System.out.print((i + 1) + ". ");
                    expenses.get(i).show();
                    total += expenses.get(i).getAmount();
                }
                System.out.printf("Total: Rs. %.2f%n", total);
            } else if (choice == 4) {
                showBalances(members, expenses);
            } else if (choice == 5) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Please enter a number from 1 to 5.");
            }
        }

        sc.close();
    }

    public static String findMember(ArrayList<String> members, String name) {
        for (String m : members) {
            if (m.equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public static void showBalances(ArrayList<String> members, ArrayList<Expense> expenses) {
        if (members.isEmpty()) {
            System.out.println("No members added yet.");
            return;
        }
        if (expenses.isEmpty()) {
            System.out.println("No expenses added yet.");
            return;
        }

        HashMap<String, Double> paidMap = new HashMap<>();
        for (String m : members) {
            paidMap.put(m, 0.0);
        }

        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
            paidMap.put(e.getPaidBy(), paidMap.get(e.getPaidBy()) + e.getAmount());
        }

        double share = total / members.size();
        System.out.println("\nBALANCES");
        System.out.println("--------");
        System.out.printf("Total: Rs. %.2f%n", total);
        System.out.printf("Per person: Rs. %.2f%n%n", share);

        HashMap<String, Double> balance = new HashMap<>();
        for (String m : members) {
            double paid = paidMap.get(m);
            double net = paid - share;
            balance.put(m, net);

            if (net > 0.01) {
                System.out.printf("%s (paid Rs. %.2f) -> gets back Rs. %.2f%n", m, paid, net);
            } else if (net < -0.01) {
                System.out.printf("%s (paid Rs. %.2f) -> owes Rs. %.2f%n", m, paid, -net);
            } else {
                System.out.printf("%s (paid Rs. %.2f) -> settled%n", m, paid);
            }
        }

        System.out.println("\nSETTLE UP");
        System.out.println("---------");

        if (members.size() < 2) {
            System.out.println("Only 1 member, nothing to split.");
            return;
        }

        ArrayList<String> givers = new ArrayList<>();
        ArrayList<String> getters = new ArrayList<>();

        for (String m : members) {
            double amt = balance.get(m);
            if (amt < -0.01) {
                givers.add(m);
            } else if (amt > 0.01) {
                getters.add(m);
            }
        }

        if (givers.isEmpty() || getters.isEmpty()) {
            System.out.println("All settled!");
            return;
        }

        int i = 0;
        int j = 0;
        while (i < givers.size() && j < getters.size()) {
            String giver = givers.get(i);
            String getter = getters.get(j);

            double owe = -balance.get(giver);
            double get = balance.get(getter);
            double pay = Math.min(owe, get);

            System.out.printf("%s pays %s -> Rs. %.2f%n", giver, getter, pay);

            balance.put(giver, balance.get(giver) + pay);
            balance.put(getter, balance.get(getter) - pay);

            if (Math.abs(balance.get(giver)) < 0.01) {
                i++;
            }
            if (Math.abs(balance.get(getter)) < 0.01) {
                j++;
            }
        }
    }
}

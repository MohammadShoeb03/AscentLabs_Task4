# Mess Bill Splitter

This is a simple Java program I made for Ascent Labs Task 4. It helps split mess or hostel expenses between group members and shows who needs to pay whom.

## What I Built

- Created two Java files: `Expense.java` and `MessBillSplitter.java`.
- Added a menu to add members, add expenses, show balances, and exit.
- Used `ArrayList` to store member names and expenses.
- Used `HashMap` to keep track of how much each member paid.
- Added expense details like who paid, the amount, and the purpose.
- Calculated the total expenses and each person's share.
- Showed who needs to pay and who needs to receive money.
- Added checks for duplicate names, empty inputs, and invalid amounts.
- Used `try-catch` to handle invalid number inputs.

## Problems I Faced

- I had some issues when entering letters instead of numbers. I fixed this using `try-catch`.
- I had to check that the person paying for an expense was already added as a member.
- I faced some issues with decimal values while calculating the final payments, so I used a small `0.01` difference.
- I also had to make sure the balances were updated after each payment.

## What I Learned

- How to use `ArrayList` and `HashMap` together.
- How to store and manage expenses in Java.
- How to calculate the total expense and each person's share.
- How to work with constructors and getters.
- How to handle invalid inputs using `Scanner` and `try-catch`.
- How to calculate and update member balances.

## How to Run

Open the project folder in CMD or a terminal and run:

```bash
javac Expense.java MessBillSplitter.java
java MessBillSplitter
```

## Technologies Used

- Java
- ArrayList
- HashMap
- Scanner
- OOP (Encapsulation)

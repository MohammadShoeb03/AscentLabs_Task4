# Mess Bill Splitter

A simple menu-driven Java program I built for Ascent Labs Task 4. It records shared hostel or mess expenses, splits them equally, and shows who needs to pay whom.

## What I Built

- Split the code into 2 files: `Expense.java` and `MessBillSplitter.java`.
- Stored member names and expenses using `ArrayList`.
- Used `HashMap` to track each member's total paid amount and net balance.
- Created a 4-option console menu to add members, add expenses, show balances, and exit.
- Added input checks for empty and duplicate names, unknown payers, invalid numeric input, zero and negative amounts, `NaN`, and `Infinity`.
- Used `sc.nextLine()` to read input and `try-catch` blocks to handle invalid numeric input.
- Used `private final` fields and getters in the `Expense` class.
- Printed total expenses and per-person share using `printf()`.
- Calculated net balances and displayed who needs to pay whom.

## Problems I Faced

- I faced issues with invalid amount inputs and fixed them using `try-catch` and `Double.isFinite()`.
- I learned that `HashMap` does not guarantee a fixed iteration order, so I used the `members` ArrayList while calculating balances.
- I used net balance instead of settling every expense separately to calculate payments between members.
- I used a `0.01` tolerance to handle small decimal differences during settlement.

## What I Learned

- How `ArrayList` and `HashMap` work together to manage expenses.
- How to calculate total expenses and equal shares.
- How net balance (`paid - share`) determines who owes money and who receives money.
- How `Math.min()` helps calculate settlement payments.
- How to handle invalid user input using `Scanner` and `try-catch`.
- How `private final` fields and getters work in Java OOP.

## How to Run

Open the project folder in CMD or a terminal and run:

```bash
javac Expense.java MessBillSplitter.java
java MessBillSplitter
```

## Technologies Used

- Java 
- Collections Framework (`ArrayList`, `HashMap`)
- `Scanner` and `try-catch` Exception Handling
- OOP (Encapsulation)

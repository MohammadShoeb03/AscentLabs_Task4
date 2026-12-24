# Mess Bill Splitter

A simple menu-driven Java program I built for Ascent Labs Task 4. It records shared hostel or mess expenses, splits them equally, and shows who needs to pay whom.

## What I Built

- Split the code into 2 files: `Expense.java` and `MessBillSplitter.java`.
- Stored member names and expenses using `ArrayList`.
- Tracked each member's total paid amount and net balance using `HashMap`.
- Built a 5-option console menu to add members, add expenses, view expenses, and show balances.
- Added input checks for empty/duplicate names, unknown payers, non-numeric input, zero/negative amounts, `NaN`, and `Infinity`.
- Read all inputs with `sc.nextLine().trim()` and parsed numbers inside `try-catch` blocks.
- Used `findMember()` for case-insensitive name matching.
- Printed currency amounts neatly using `printf()` (`Rs. %.2f`).
- Generated a net settle-up list showing who pays whom, handling cases like no members, no expenses, 1 member, or all settled.

## Problems I Faced

- Initially, I only checked `amount <= 0`, which still allowed `NaN` and `Infinity`. I later added `!Double.isFinite(amount)` in both `Expense` and `main()`, plus null/empty checks in `Expense`.
- `HashMap` (`balance.keySet()`) does not guarantee order, so I looped over the `members` `ArrayList` instead during settle-up to keep the output order consistent.
- Instead of settling each bill separately (which creates extra small transfers), I used net balance so payments happen directly in fewer steps.
- `double` division leaves tiny decimal remainders, so I used a `0.01` tolerance when comparing balances.

## What I Learned

- How `ArrayList` and `HashMap` work together for tracking and totaling expenses by name.
- How net balance (`paid - share`) and a `while` loop with `Math.min()` match givers with receivers.
- Why `Scanner.nextLine()` with parsing is safer than `nextInt()` for console menus.
- Why `HashMap` iteration order differs from `ArrayList`, and the rounding limits of `double`.

## Future Improvements

- Use `BigDecimal` or integer paise instead of `double` to avoid 1-paisa rounding gaps.
- Save expenses to a file so data stays after closing the program.
- Support unequal splits when not everyone joins an expense.

## How to Run

Open the project folder in CMD or a terminal and run:

```bash
javac *.java
java MessBillSplitter
```

## Technologies Used

- Java (JDK)
- Collections Framework (`ArrayList`, `HashMap`)
- `Scanner` and `try-catch` Exception Handling
- OOP (Encapsulation)

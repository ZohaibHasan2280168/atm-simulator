# 🏧 ATM Simulator — Java

A console-based **ATM Simulator** built in Java that mimics real ATM operations including cash withdrawal, deposit, and balance inquiry — all through an interactive terminal menu.

---

## 📌 Features

- Interactive console menu (loops until Exit is chosen)
- Withdraw cash with balance validation
- Deposit funds with confirmation
- Check current balance anytime
- Clean formatted output with status icons (✓ / ✗ / ⚠)
- Enhanced switch expression (Java 14+)

---

## 🗂️ Project Structure

```
atm-simulator/
├── src/
│   ├── UserAccount.java   ← Stores balance, handles deposit/withdraw
│   ├── ATMachine.java     ← Menu display and option handling
│   └── Main.java          ← Entry point, launches ATM session
└── README.md
```

---

## 🧠 OOP Concepts Used

| Concept | Where Applied |
|---|---|
| **Encapsulation** | `accountBalance` is private in `UserAccount` |
| **Composition** | `ATMachine` contains a `UserAccount` object |
| **Enhanced Switch** | `handleMenuOption()` uses Java 14+ switch expression |
| **Input Validation** | Amount checked before every transaction |

---

## ▶️ How to Run

### Using Terminal
```bash
cd src
javac *.java
java Main
```

### Using IntelliJ IDEA
1. Open the `atm-simulator` folder as a project
2. Right-click `Main.java` → **Run 'Main'**

---

## 💡 Sample Output

```
═══════════════════════════════════════
       Welcome to JavaATM Simulator    
═══════════════════════════════════════
  Developed by: Zohaib Hassan
  Account loaded with PKR 5,000 balance
═══════════════════════════════════════

╔══════════════════════════════╗
║         ATM MAIN MENU        ║
╠══════════════════════════════╣
║  1. Withdraw Cash            ║
║  2. Deposit Cash             ║
║  3. Check Balance            ║
║  4. Exit                     ║
╚══════════════════════════════╝

  Enter your choice (1-4): 1
  Enter withdrawal amount (PKR): 2000

  ✓  Withdrawn PKR 2000.00 successfully.
  ►  Remaining Balance: PKR 3000.00
```

---

## 📚 Topics Covered

- Java Classes and Objects
- Encapsulation (private fields + public methods)
- Object Composition
- Enhanced Switch Expression
- Console I/O with `Scanner`
- Input Validation and Error Handling

---

## 👤 Author

**Zohaib Hassan**  
GitHub: [@ZohaibHasan2280168](https://github.com/ZohaibHasan2280168)

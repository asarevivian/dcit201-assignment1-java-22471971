# DCIT 201 – Encapsulation

## BankAccount

Create a `BankAccount` class that uses encapsulation to protect its data. All fields are private, and access is provided through a constructor and public methods.

```java
public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }

        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance -= amount;
    }
}
```

## Test program

```java
public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC001", "Ama Mensah", 500.0);

        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Holder: " + account.getAccountHolderName());
        System.out.println("Initial balance: " + account.getBalance());

        account.deposit(250.0);
        System.out.println("Balance after deposit: " + account.getBalance());

        account.withdraw(100.0);
        System.out.println("Balance after withdrawal: " + account.getBalance());

        account.setAccountHolderName("Ama K. Mensah");
        System.out.println("Updated holder: " + account.getAccountHolderName());
    }
}
```

## Sample output

```text
Account: ACC001
Holder: Ama Mensah
Initial balance: 500.0
Balance after deposit: 750.0
Balance after withdrawal: 650.0
Updated holder: Ama K. Mensah
```

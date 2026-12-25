# DCIT 201 Assignment 1

**Name:** [YOUR NAME]
**Student ID:** 22471971
**Repository:** https://github.com/asarevivian/dcit201-assignment1-java-22471971

## Question 1: Encapsulation

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 2000: true
Deposit 500 (Kofi): true
Deposit -50: false
Withdraw 100, wrong PIN: false
Withdraw 200: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Withdraw more than balance: false
Deposit 6000: true
Withdraw 4600 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Withdraw with old PIN: false
Caught: Phone number must be 10 digits starting with 0
Ama's transactions: 4
Ama Mensah (024****567): GHS 7500.00
Kofi Boateng (020****543): GHS 800.00
```

### In your README

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because no other code needs to know the PIN. If balance were public, any code could set it to any value, even a negative one, skipping the PIN check, daily limit and transaction count.

## Question 2: Inheritance

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error after trying to override getRegistrationNumber() in Taxi:

```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is final in Vehicle, so subclasses cannot override it.

## Question 3: Polymorphism

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Abena Owusu | Salaried | GHS 4000.00
S002 | Yaw Asante | Hourly | GHS 3500.00
S003 | Efua Sam | Commission | GHS 3000.00
S004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus for Abena Owusu: GHS 400.00
15% bonus for Abena Owusu: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Sam sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### In your README

The overloaded calculateBonus methods show compile-time polymorphism. The overridden calculatePay() and getRole() methods show run-time polymorphism. Each employee prints the correct role because Java chooses the method from the actual object, not the array type.

## Question 4: Abstraction

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to student@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc12345: Lab moved to Room 2. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README

Compiler error after trying new Notification(...) in main:

```
NotificationTest.java:13: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is an abstract class because all notifications share fields and the send() logic, but some methods differ by channel. Schedulable is an interface because it describes an ability that only SMS and email have.

## Use of AI

I used Claude (an AI tool by Anthropic) to generate the Java code, test programs, this README and the written answers, and to fix errors.

# DCIT 201 Assignment 1 (Java)

**Name:** Asamoah Edwin Mantey  
**Student ID:** 22446821  
**Repository:** https://github.com/edwinasamoah79-art/dcit201-assignment1-java-22446821

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to self: false
Kofi withdraws 1000 (more than balance): false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 4321: true
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (059****113): GHS 9200.00 | transactions: 3
Kofi Boateng (055****028): GHS 300.00 | transactions: 1
```

### In your README

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. A setter would let any code skip those checks. There is no `getPin()` because no outside code needs to read the PIN. The wallet checks it itself, so exposing it would only let someone steal it and use it.

If `balance` were public, any class could write `wallet.balance = 1000000;` or make it negative. That would bypass the PIN, the daily limit and the transaction count, and the records could no longer be trusted.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives this error:

```text
Taxi.java:11: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports its registration number the same way.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 2500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 20000.00
Kwame Addo is on a fixed amount
```

### In your README

**Compile-time polymorphism** is the overloading in `Payroll`: there are two `calculateBonus` methods, and the compiler picks one from the arguments.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()`. It is used in `toString()` and `totalPayroll()`.

Each employee prints the correct role although the array type is `Employee[]` because Java chooses an overridden method using the actual object at run time, not the type of the variable. This is called dynamic dispatch.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
SMS to 0594465113: Lectures start on Monday. (GHS 0.05)
SMS to 0550329028: Reminder: register your course... (GHS 0.10)
Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: Class moved to Room 2. (GHS 0.00)
FAILED: invalid Email recipient wrong.address
Total cost: GHS 0.15
SMS to 0594465113 scheduled for 2027-01-15 08:00
SMS to 0550329028 scheduled for 2027-01-15 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### In your README

Writing `new Notification("a", "b")` in `main` gives this error:

```text
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract. Some of its methods have no body, so Java does not allow an object of it to be created.

`Notification` is an abstract class because all channels share state (recipient and message) and code (the getters and `send()`). `Schedulable` is an interface because it only describes an ability that some notifications have and others do not. A class can extend only one class but can also implement interfaces.


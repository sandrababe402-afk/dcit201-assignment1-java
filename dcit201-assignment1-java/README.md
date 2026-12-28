# DCIT 201 Programming I: Assignment 1

**Name:** YOUR_NAME
**Student ID:** STUDENT_ID
**Repository:** https://github.com/GITHUB_USERNAME/dcit201-assignment1-java-STUDENT_ID

## How to run each question

Start each block from the top-level folder.

### Question 1
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4
```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Output

### Question 1
```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Withdraw more than balance: false
Withdraw 4500 (over daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN to 4321: true
Withdraw with old PIN: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Question 2
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 35 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Question 3
```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Arthur | Commission | GHS 3000.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Bonus (10%) for Akosua Owusu: GHS 400.00
Bonus (15%) for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### Question 4
```
SMS to 0241234567: Class is at 8am. (GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available... (GHS 0.00)
FAILED: invalid Email recipient kofi.ug.edu
Push to tok_abc12345: New assignment posted. (GHS 0.00)
FAILED: invalid Push recipient tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

## In your README

### Question 1
There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` because other code never needs to read the PIN; it only passes one in to be checked. If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

### Question 2
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
Compiler error after trying to override `getRegistrationNumber()` in `Taxi`:
```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
The method is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports its registration number the same way.

### Question 3
Compile-time polymorphism: the two overloaded `calculateBonus` methods in `Payroll`. The compiler chooses one from the arguments.

Run-time polymorphism: the overridden `calculatePay()` and `getRole()` methods. Java chooses the version while the program runs.

Each employee prints the correct role even in an `Employee[]` because the array type only limits which methods can be called. The method that runs depends on the actual object. `toString()` calls `getRole()` and `calculatePay()`, so the subclass versions are used.

### Question 4
Compiler error after trying `new Notification("a", "b")` in `main`:
```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```
`Notification` is abstract: it has methods with no body, so Java will not create an object of it.

`Notification` is an abstract class because all notifications share fields, a constructor and the `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have (SMS and email, but not push).

## Use of AI tools
I used Claude (Anthropic) to generate the Java code, the test programs and the draft of this README, including the written answers. Our lecturer said this use of AI is allowed.

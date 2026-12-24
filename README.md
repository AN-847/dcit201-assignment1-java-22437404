# DCIT 201 Assignment 1 – Java

**Name:** Apoga Nelly  
**Student ID:** 22437404  
**Repository:** https://github.com/AN-847/dcit201-assignment1-java-22437404

## How to run
Open a terminal inside the relevant question folder, compile the files, then run its test class. Do not add package statements.

### Question 1 – Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```
This question uses pattern matching with `instanceof`, which requires Java 16 or later.

### Question 4 – Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 – README answers
There is no `setBalance()` because it would allow outside code to change the wallet balance without checking the deposit and withdrawal rules. There is no `getPin()` because the PIN is private information and other classes should not be able to read it. If balance were public, any code could change it to a negative amount or an incorrect value without using the wallet methods.

## Question 2 – README answers
### Class hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`getRegistrationNumber()` is declared `final` in Vehicle. A final method cannot be overridden by a subclass. I tested this by attempting to override it in Taxi, and the Java compiler produced the following error:

```text
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
This prevents subclasses from changing the behaviour of that method.


## Question 3 – README 
answers
Compile-time polymorphism is shown by the two overloaded `calculateBonus()` methods. The compiler chooses the method based on the arguments supplied.

Run-time polymorphism is shown when methods such as `calculatePay()` and `getRole()` are called through an `Employee` reference. The actual object decides which overridden method runs.

Each employee prints the correct role because `toString()` calls `getRole()` and `calculatePay()`. Java uses the actual object's overridden methods, even though the array type is `Employee[]`.

## Question 4 – README answers
I tested creating an object using `new Notification(...)`, and the Java compiler produced the following error:

```text
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
            Notification test = new Notification("0241234567", "Test message");
                                ^
1 error
```

Notification is abstract because it represents the general idea of a notification. It contains common information such as the recipient and message, but it does not define the exact behaviour of every notification channel. SMS, email and push notification classes provide their own implementations of the abstract methods.

Schedulable is an interface because it describes a capability that some notification classes can perform. SMS and email notifications implement this interface because they can be scheduled, while push notifications do not implement it.

### Question 1 output
```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Apoga Nelly (024****036): GHS 4500.00
Apoga Kelvin (053****086): GHS 1000.00
```

### Question 2 output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 21.00

Reg: GW-2345-25 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 60.00

Reg: GT-3456-26 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 60.00

Reg: GV-4567-27 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 120.00
```

### Question 3 output
```text
ID: ST001 | Name: Apoga Rauf | Role: Salaried | Pay: GHS 4000.00
ID: ST002 | Name: Apoga Sadia | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Apoga Rayan | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Apoga Majid | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 12075.00
10% bonus: GHS 400.00
15% bonus: GHS 600.00
Apoga Rauf receives a monthly salary.
Apoga Sadia worked 170.0 hours.
Apoga Rayan made sales of GHS 10000.00.
Apoga Majid is on a fixed stipend.
```

### Question 4 output
```text
Channel: SMS | Recipient: 0533229067 | Message: This is a short SMS message fo... | Cost: GHS 0.05
Channel: SMS | Recipient: 0536895811 | Message: This SMS message is deliberate... | Cost: GHS 0.10
Channel: Email | Recipient: nelly@example.com | Message: Your lecture has been moved. | Cost: GHS 0.00
Channel: Push | Recipient: tok_123456789 | Message: A new notice is available. | Cost: GHS 0.00
Failed: invalid recipient for Email
Total cost: GHS 0.15
SMS scheduled for 2026-12-22 08:00
SMS scheduled for 2026-12-22 08:00
Email scheduled for 2026-12-22 08:00
```

## AI tool statement
I used ChatGPT to help me understand the assignment requirements, prepare and review parts of the Java code, and explain the programming concepts. 

# DCIT 201 Assignment 1 – Java OOP

- **Full Name:** Teye-Wayo Mavis Marteykie
- **Student ID:** 22443766
- **Repository Link:** https://github.com/nellyakos35-prog/dcit201-assignment1-java-22443766

## How to Run Each Question
- **Q1 (Encapsulation):** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2 (Inheritance):** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3 (Polymorphism):** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4 (Abstraction):** `cd q4-abstraction && javac *.java && java NotificationTest`

## Program Outputs

### Q1 Output
```text
=== Q1: MoMoWallet Test ===
Valid deposit (2000.00): true
Invalid deposit (-50.00): false
Withdraw wrong PIN: false
Successful withdraw (300.00): true
Transfer 500.00 Ama -> Kwame: true
Transfer to self (should fail): false
Transfer to null (should fail): false
Withdraw > balance (5000.00): false
Withdraw breaking daily limit (4500.00): false
Change PIN (wrong old): false
Change PIN (invalid new): false
Change PIN (valid): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.
Final Wallets:
Ama Mensah (024****567): GHS 6200.00 | Transactions: 4
Kwame Boateng (055****543): GHS 500.00 | Transactions: 1
```

### Q2 Output
```
=== Q2: Transport Fares Test (20 km trip) ===
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20km Fare: GHS 19.00
Reg: GW-5678-24 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 48.00
Reg: AS-9012-23 | Capacity: 45 | Company: STC | 20km Fare: GHS 55.00
Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 97.50
```

### Q3 Output
```
=== Q3: Staff Payroll Test ===
STF-001 | Kofi Annan | Salaried | GHS 4500.00
STF-002 | Abena Osei | Hourly | GHS 4375.00
STF-003 | Yaw Mensah | Commission | GHS 3500.00
STF-004 | Efua Darko | Intern | GHS 1200.00

Total Payroll: GHS 13575.00
Default Bonus (10%) for Kofi Annan: GHS 450.00
Custom Bonus (15%) for Kofi Annan: GHS 675.00

Descriptions:
Kofi Annan is on a fixed amount.
Abena Osei worked 170.0 hours.
Yaw Mensah sold GHS 15000.00.
Efua Darko is on a fixed amount.
```

### Q4 Output
```
=== Q4: Student Notification Service Test ===
[SMS] Sent to 0241234567: "Class moved to Room NNB 2." (Cost: GHS 0.05)
[SMS] Sent to 0559876543: "Reminder: Your DCIT 201 OOP as..." (Cost: GHS 0.10)
[Email] Sent to student@ug.edu.gh: "Your midterm results have been..." (Cost: GHS 0.00)
[Push] Sent to tok_abc1234567: "New lecture slides uploaded." (Cost: GHS 0.00)
[SMS] FAILED: Invalid recipient (12345)

Total Cost of valid notifications: GHS 0.15

Scheduling valid Schedulable notifications:
[SMS] Scheduled for 0241234567 at 2026-12-28 08:00
[SMS] Scheduled for 0559876543 at 2026-12-28 08:00
[Email] Scheduled for student@ug.edu.gh at 2026-12-28 08:00
```

Q1: Encapsulation
MoMoWallet has no setBalance() so that no outside code can arbitrarily change the balance without going through the validation rules in deposit(), withdraw(), and transfer(). It has no getPin() so the secret PIN cannot be read or leaked outside the class. If balance were public, any external code could set it to a negative value, add unlimited money for free, or bypass the daily withdrawal limit and PIN check.

Q2: Inheritance
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

When trying to override getRegistrationNumber() in Taxi, the compiler produces:
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle; overridden method is final

This happens because getRegistrationNumber() is marked final in Vehicle, preventing subclasses from changing a vehicle's registration number behavior.

Q3: Polymorphism
• Compile-time polymorphism: The two overloaded calculateBonus(Employee e) and calculateBonus(Employee e, double percent) methods in Payroll, which the compiler resolves based on the number of arguments passed.
• Run-time polymorphism: Calling calculatePay() and getRole() on each object in the Employee[] array, including inside Employee.toString(). Each employee prints the correct role even though the array type is Employee[] because Java uses dynamic dispatch at runtime to invoke the overridden method belonging to the actual object's class.

Q4: Abstraction
When trying new Notification(...) in NotificationTest.main, the compiler produces:
error: Notification is abstract; cannot be instantiated

This happens because an abstract class is an incomplete blueprint containing abstract methods with no body. Notification is an abstract class because all notifications share common state (recipient, message) and shared logic (final send()). Schedulable is an interface because scheduling is an optional capability that only some subclasses (SmsNotification, EmailNotification) implement, while PushNotification does not.

AI Tool Statement

I used Gemini to organize the Java code, folder structure, and documentation for this assignment, and I compiled, tested, and verified all programs locally before submitting.
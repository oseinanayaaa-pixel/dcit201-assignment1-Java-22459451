# dcit201-assignment1-Java-22459451
Name : Nana Yaa Agyeiwaa Osei

Student ID: 22459451

Repository:git@github.com:oseinanayaaa-pixel/dcit201-assignment1-Java-22459451.git

## Question 1: Encapsulation

How to run:
```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:
```
Valid deposit (true): true
Invalid deposit (false): false
Wrong PIN (false): false
Withdraw 500 (true): true
Transfer 300 (true): true
More than balance (false): false
Over daily limit (false): false
Null receiver (false): false
Same wallet (false): false
Change PIN (true): true
Old PIN after change (false): false
New PIN too short (false): false
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00
Transactions: 3 and 1
```

In your README:

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret. If balance were public, any code could change it to any value, even a negative one, without a PIN or daily limit.

## Question 2: Inheritance

How to run:
```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-1357-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 120.00
```

In your README:

Class hierarchy:
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```
Compiler error when Taxi overrides getRegistrationNumber():
```
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared final in Vehicle, so a subclass is not allowed to override it.

## Question 3: Polymorphism

How to run:
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:
```
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2750.00
I004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11450.0
Bonus (10%): GHS 400.0
Bonus (15%): GHS 600.0
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 15000.0
Yaw Asante is on a fixed amount
```

In your README:

Compile-time polymorphism is the two calculateBonus methods (overloading). Java picks one from the arguments when compiling.

Run-time polymorphism is calculatePay() and getRole() being overridden. Java picks the method from the real object while the program runs, so each employee shows the correct role even though the array type is Employee[].

## Question 4: Abstraction

How to run:
```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:
```
SMS to 0241234567: Class is at 10am (GHS 0.05)
SMS to 0209876543: Reminder: the DCIT 201 lab hol... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are ready for vie... (GHS 0.00)
Push to tok_abc12345: New notice posted (GHS 0.00)
Failed: invalid recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
SMS to 0209876543 scheduled for 2027-01-10 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-10 09:00
```

In your README:

Compiler error for new Notification(...):
```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract, so it cannot be turned into an object. It has methods with no body that subclasses must write.

Notification is an abstract class because all notifications share fields and the send() code. Schedulable is an interface because it is only an ability that some notifications have (SMS and email, but not push).

## AI use

I used Claude (an AI tool) , to explain certain terms in this README, and to guide me in using GitHub.

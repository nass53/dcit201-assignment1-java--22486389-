# dcit201-assignment1-java--22486389-

*Full Name: Anass Abdallah
*Student ID: 22486389
*Repository Link: https://github.com/nass53/dcit201-assignment1-java--22486389-.git

Question 1 - Encapsulation
How To Run: 
    cd encapsulation
    javac *.java
    java WalletTest

    Output: 
        Mobile Money Tests
        Valid Deposit:true
        Invalid Deposit:false
        Wrong Pin Withdrawal Attempt:false
        Successful Withdrawal:true
        Wallet To Wallet Transfer:true
        Withdrawal Above Available Balance:false
        Change Pin:true
        Withdrawal Exceeding Daily Limit:false
        Invalid Phone Number:
        Error Occured:Phone number must have 10 digits starting with 0
        Final Wallet Details
        Anass Abdallah (050****845): GHS 2000.00
        Fati Anass (055****952): GHS 700.00
        Total Transactions By Abdallah:3
        Total Transactions By Fati:1

*The class has no setBalance() method because the balance should not be changed directly from outside the class. Instead, the balance is controlled through methods such as deposit(), withdraw() and transfer() since their values impact the balance. 

*There is also no getPin() method because the PIN is private and confidential. Giving access to other classes may cause exposure of sensitive customer information with the risk of breaching security. 


Question 2 - Inheritance 
How To Run: 
    cd inheritance
    javac *.java
    java VehicleTest
                            Output
Reg: GT-5678-23 | Capacity: 20 Company: Madina - Nkawkaw
Fare: GHS 40.00
Reg: GT-9012-26 | Capacity: 30 Company: Kumasi - Accra | Wifi: true
Fare: GHS 60.00

    *Class Hierachy
        Vehicle [Trotro, Taxi, IntercityBus(VipBus)]
    
    *The getRegistrationNumber() method is declared as final in the Vehicle class to prevent subclasses from overriding it.

    Override
    *error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() 
    *This error occured because getRegistrationNumber() method was declared as Final in the parent class, Vehicle making it impossible to override with a subclass.

    Question 3 - Polymorphism
How To Run: 
    cd polymorphism
    javac *.java
    java PayrollTest
                        Output
Employee Pay Is Fixed
Hours worked: 170.0
Sales: GHS 10000.0

*The array stores different subclass objects using the parent class reference Employee[]. Java can call the overridden getRole()values belonging to each object's actual class.

Question 4 - Abstraction
How To Run: 
    cd abstraction
    javac *.java
    java NotificationTest
                Output
                SMS to 0505146849: Lectures commence on Monday, 4... (Cost: GHS 0.05)
Email to aanass001@st.ug.edu.gh: Lectures commence on Monday, 4... (Cost: GHS 0.00)
Push to tok_1234567890: DCIT 201 Lab Assignment 1 is d... (Cost: GHS 0.00)
SMS to 0505146845: Dear Computer Science students... (Cost: GHS 0.10)
Email to student@example.com: DCIT 211 Class has been cancel... (Cost: GHS 0.00)
Push to tok_9876543210: Your course registration has b... (Cost: GHS 0.00)
Sorry! Failed to send notification: Invalid recipient.

Total Notification Cost: GHS 0.15

   SCHEDULING NOTIFICATIONS    
        SMS Notification to 0505146849 scheduled for 2026-12-28 08:00 AM: Lectures commence on Monday, 4th January. Please check your timetable and be present in class. Attendance will be taken!
        Email Notification to aanass001@st.ug.edu.gh scheduled for 2026-12-28 08:00 AM: Lectures commence on Monday, 4th January. Please check your timetable and be present in class. Attendance will be taken!
        SMS Notification to 0505146845 scheduled for 2026-12-28 08:00 AM: Dear Computer Science students, the DCIT 201 lab on object-oriented programming will cover encapsulation, inheritance, polymorphism and abstraction. Bring your laptop when attending the tutorial class and ensure you have the necessary software installed.
        Email Notification to student@example.com scheduled for 2026-12-28 08:00 AM: DCIT 211 Class has been cancelled!!

    *Compiler Error: "NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        new Notification("x", "y");
            ^
                1 error"

    *Error Explanation: This error occurred because I tried to create an object directly from the Notification class. However, Notification is an abstract class, which means it cannot be used to create objects directly.

    *Notification is an abstract class because it specifies the properties of objects which can be inherited but Schedulable is an interface because it defines the actions of a paticular object.

AI Declaration: I used Claude Code to explain certain concepts as well as understanding and fixing bugs in my code.
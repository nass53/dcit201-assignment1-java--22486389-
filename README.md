# dcit201-assignment1-java--22486389-
Question 1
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

Question 2
Class Hierachy
*Vehicle [Trotro, Taxi, IntercityBus(VipBus)]
Override
*error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() 
*This error occured because getRegistrationNumber() method was declared as Final in the parent class, Vehicle making it impossible to override with a subclass.


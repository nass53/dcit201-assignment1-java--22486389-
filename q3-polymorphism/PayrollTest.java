/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 3
 */

public class PayrollTest {
   
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "S001", 3000);
        staff[1] = new HourlyEmployee("Anass Abdallah", "H001", 20, 170);
        staff[2] = new CommissionEmployee("Esi Amable", "C001", 1500, 10000, 0.05);
        staff[3] = new Intern("Ebenezer Baidoo", "I001");
        
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
}
    }

    


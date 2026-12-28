// Name: YOUR_NAME | Student ID: STUDENT_ID | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Efua Arthur", "C003", 1500, 30000, 0.05),
            new Intern("Kwame Addo", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

// Name: Apoga Nelly | Student ID: 22437404 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 4000),
            new HourlyEmployee("Kojo Asare", "ST002", 25, 170),
            new CommissionEmployee("Abena Owusu", "ST003", 2000, 10000, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}

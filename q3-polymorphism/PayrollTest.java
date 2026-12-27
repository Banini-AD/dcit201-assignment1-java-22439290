  public class PayrollTest {
    public static void main(String[] args) {

      Employee emp1 = new  Employee("Ama", "EMP1", 3500);

      Employee emp2 = new HourlyEmployee("Eddy", "EMP2", 20, 175);

      Employee emp3 =  new CommissionEmployee("Elvis", "EMP3", 1800, 15000, 0.08);

      Employee emp4 =  new Intern("Kojo", "INT1");

        Employee[] staff = {emp1, emp2, emp3, emp4 };

        for (Employee e : staff) {
            System.out.println(e );
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sampleEmp = staff[0];
        System.out.println("\nBONUS CHECK (" + sampleEmp.getName() + ")");
        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(sampleEmp));
        System.out.printf("Bonus (20%%):  GHS %.2f%n", Payroll.calculateBonus(sampleEmp, 20));

        System.out.println("\n");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
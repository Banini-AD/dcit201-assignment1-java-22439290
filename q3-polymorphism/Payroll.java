public class Payroll {
  public static double totalPayroll (Employee[] staff){
    double total = 0;
    for (Employee emp: staff ){
      total += emp.calculatePay();
    }

    return total;
  }

  public static double calculateBonus(Employee emp) {
        return emp.calculatePay() * 0.10;
    } 

  public static double calculateBonus(Employee emp, double percent) {
        return emp.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hou) {
            return hou.getName() + " worked " + hou.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee com) {
            return com.getName() + String.format(" sold GHS %.2f.", com.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}

/* 

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 3

*/
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return this.name;
    }

    public String getStaffId() {
        return this.staffId;
    }

    public double calculatePay() {
        return this.monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return "Staff Id: " + this.staffId + " | Staff Name: " +  this.name + " | Staff Role: " + this.getRole() + " | Staff Pay: " +  String.format("%.2f", this.calculatePay());
    }
}

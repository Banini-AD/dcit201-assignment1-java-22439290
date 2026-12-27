/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 2

*/
public class Taxi extends Vehicle {
  private boolean airConditioned;

  public Taxi (String reg, double baseFare, boolean airConditioned){
    super(reg, 4, baseFare);
    this.airConditioned = airConditioned;
  }

@Override
  public double calculateFare(double km){
    if(airConditioned){
        return super.calculateFare(km) + (0.2 * super.calculateFare(km));
    }
 
    return super.calculateFare(km);
  }

  @Override
  public String getDetails(){
    return super.getDetails() + " | A/C: " + airConditioned;
  }

  @Override
  public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
}

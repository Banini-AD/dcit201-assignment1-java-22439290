/* 

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 2

*/
public class Trotro extends Vehicle{
  private String route;

  public Trotro (String registrationNumber, int capacity, double
baseFare, String route){
  super(registrationNumber, capacity, baseFare);

  this.route = route;
}

@Override
public double calculateFare(double km){
    return super.baseFare + (0.80 * km);
  }

@Override
  public String getDetails(){
    return super.getDetails() + " | "  + this.route;
  }
}

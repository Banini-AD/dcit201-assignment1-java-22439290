/* 

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 2

*/
public class VehicleTest {
  public static void main (String[] args){

    Trotro veh1 = new Trotro("GR-1234-24", 15, 2.50, "Accra - Nsawam");

    Taxi veh2 = new Taxi("GW-0337-20", 3.50, true);

    IntercityBus veh3 = new IntercityBus("GN-3848-26", 35, 6, "Voltic");


    VipBus veh4 = new VipBus("NW-1212-25", 41, 5, "H & H", true);

    Vehicle[] vehicles = {veh1,veh3,veh4};

    for(Vehicle veh: vehicles){
      System.out.println(veh.getDetails() );
      System.out.printf("Fare (GHS): %.2f%n" , veh.calculateFare(20));
      System.out.println("\n");
    }

    System.out.println(veh3.getRegistrationNumber());
  }
}

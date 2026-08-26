public class Car extends Vehicle_Registration {
   public int numberOfseats;

    @Override
    void displayInfo() {
        System.out.println("Car Model:" + getVehicleModel()+ "Car Year:" + getModelYear() + "Car Made:" + getManfacturedIn() + "Seats:" + numberOfseats);
    }
public Car (String model, int year, String manfacturedIn, int numberOfseats){
        super(model, year,manfacturedIn);
        this.numberOfseats = numberOfseats;
}
}

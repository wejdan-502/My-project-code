public class Motorcycle extends Vehicle_Registration {

    public int engineCapacity;

    public Motorcycle(String model, int year, String manfacturedIn) {
        super(model, year, manfacturedIn);
    }

    @Override
    void displayInfo() {
        System.out.println("Motorcycle Model:" + getVehicleModel() + " Motorcycle Year:" + getModelYear() + "Motorcycle Made in:" + getManfacturedIn() + "Engine Capacity" + engineCapacity);

    }

}

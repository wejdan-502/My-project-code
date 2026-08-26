public class Turck  extends  Vehicle_Registration{

    public int loadCapacity;

    public Turck(String model, int year, String manfacturedIn) {
        super(model, year, manfacturedIn);
    }

    @Override
    void displayInfo () {
        System.out.println("Turck Model:" + getVehicleModel() + "Turck Year:" + getModelYear() + "Turck Made in:" + getManfacturedIn() + "Load Capacity" + loadCapacity );
    }
}

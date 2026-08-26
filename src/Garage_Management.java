import java.util.ArrayList;
public class Garage_Management {
 // this array can delete any vehicle
    private ArrayList <Vehicle_Registration> vehicle =new ArrayList<>();

    public void  addVehicle (Vehicle_Registration v) {
        vehicle.add (v);
        System.out.println("The Vehicle has been Successfully added!");

    }
    public void addVehicle(String model, int year, String manfactyredIn) {
        Car newCar = new Car(model, year, manfactyredIn,4);
        vehicle.add(newCar);
        System.out.println("The New Car has been added:" + model);
    }

public void removeVehicle (String model) {
    for (int i = 0; i < vehicle.size(); i++)
    {
            if (vehicle.get(i).getVehicleModel().equalsIgnoreCase(model)) {
                vehicle.remove(i);
                System.out.println("The vehicle with model " + model + " has been successfully removed.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }


    public void removeVehicle(int year) {
        for (int i = 0; i < vehicle.size(); i++) {
            if (vehicle.get(i).getModelYear() == year) {
                vehicle.remove(i);
                System.out.println("The vehicle from year " + year + " has been successfully removed.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    public void
    displayAllVehicles() {
        if (vehicle.isEmpty()) {
            System.out.println("The garage is empty!");
        } else {
            System.out.println("--- Garage Vehicles List ---");
            for (Vehicle_Registration v : vehicle) {
                v.displayInfo();
                System.out.println("----------------------------");
            }
        }
    }
}


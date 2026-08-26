//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Garage_Management MyGarage =new Garage_Management();
    Car car1 = new Car("Toyota" ,  2024, "Japan",  4);
    MyGarage.addVehicle(car1);
    MyGarage.addVehicle("Ford" ,   2023, "USA");
    System.out.println("All The Vehicle after add");
    MyGarage.displayAllVehicles();
    System.out.println(" Delete experience by model");
    MyGarage.removeVehicle("Toyota");
    System.out.println("All The Vehicle after delete");
    MyGarage.displayAllVehicles();
    }



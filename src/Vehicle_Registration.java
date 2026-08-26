abstract class Vehicle_Registration {

    abstract void displayInfo();
     private String VehicleModel;
     private int  ModelYear;
     private String ManfacturedIn;
     public Vehicle_Registration(String vehicleModel, int modelYear, String manfacturedIn){
         this.VehicleModel = vehicleModel;
                 this.ModelYear = modelYear;
                         this.ManfacturedIn = manfacturedIn;
     }

    public void setVehicleModel(String vehicleModel) {
       VehicleModel = vehicleModel;
    }
    public void setModelYear(int modelYear){
        ModelYear = modelYear;
    }
    public void setManfacturedIn(String manfacturedIn){
        ManfacturedIn = manfacturedIn;
    }

    public String getVehicleModel() {
        return VehicleModel;
    }

    public int getModelYear() {
        return ModelYear;
    }

    public String getManfacturedIn() {
        return ManfacturedIn;
    }

}

public class Main {
    public static void main(String[] args){
        Driver driver1= new Driver("Arman", "A12345");
        Driver driver2= new Driver("Adil", "B67890");
        Car car=new Car("Toyota",2022,4,"Petrol");
        Motorcycle motorcycle=new Motorcycle("Yamaha",2021,false);
        Truck truck=new Truck("Volvo",2020,15.5,6);
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        Vehicle[] vehicles={car,motorcycle,truck};
        for(Vehicle vehicle: vehicles){
            System.out.println("\n---Vehicle information---");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println("---Driver information---");
            vehicle.displayDriverInfo();
        }

    }
}

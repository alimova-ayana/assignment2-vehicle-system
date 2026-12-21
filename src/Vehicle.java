public abstract class Vehicle {
    protected String brand;
    protected Driver driver;
    private int year;

    public Vehicle(String brand, int year){
        this.brand=brand;
        this.year=year;
    }
    public int getYear(){
        return year;
    }
    public void setDriver(Driver driver){
        this.driver=driver;
    }
    public void displayDriverInfo(){
        if(driver!=null){
            driver.displayDriverInfo();
        }else{
            System.out.println("No driver assigned.");
        }
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo(){
        System.out.println("Brand:"+brand);
        System.out.println("Year:"+year);
    }

}

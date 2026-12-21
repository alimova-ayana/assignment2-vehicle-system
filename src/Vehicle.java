public abstract class Vehicle {
    protected String brand;
    private int year;

    public Vehicle(String brand, int year){
        this.brand=brand;
        this.year=year;
    }
    public int getYear(){
        return year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo(){
        System.out.println("Brand:"+brand);
        System.out.println("Year:"+year);
    }

}

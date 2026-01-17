public class Car {
    private String brand;
    private int year;


    public Car(String brand, int year){ // constructor
        this.brand = brand;
        setYear(year);

    }
    public String getBrand() {
        return brand;
    }
    public int getYear() {
        return year;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setYear(int year) {
        if( year > 1885) {
            this.year = year;
        }
        else {
            System.out.println("Invalid year");
        }
    }
}


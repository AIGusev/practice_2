package practice_2;

public class Car {

    String brand;
    int year;

    public Car(String someBrand, int someYear){
        brand = someBrand;
        year = someYear;
    }

    public String getBrand(){
        return brand;
    }

    public int getYear(){
        return year;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setYear(int year) {
        this.year = year;
    }

    void print(){
        System.out.println("Марка автомобиля: " + getBrand());
        System.out.println("Год выпуска: " + getYear() + " год");
    }
}

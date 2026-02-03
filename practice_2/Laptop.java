package practice_2;

public class Laptop {

    String brand;
    int price;

    public Laptop(String someBrand, int somePrice) {
        brand = someBrand;
        price = somePrice;
    }

    public String getBrand() {
        return brand;
    }

    public int getPrice() {
        return price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void printInfo() {
        System.out.println("Ноутбук: " + getBrand());
        System.out.println("Цена: " + getPrice());
    }
}

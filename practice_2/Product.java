package practice_2;

public class Product {

    String name;
    int price;

    public Product(String someName, int somePrice){
        name = someName;
        price = somePrice;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int applyDiscount(int discount){
        if (discount >= price) {
            System.out.println("Скидка не может быть больше или равняться цене товара");
            return price;
        }
        return price = price - discount;
    }
}

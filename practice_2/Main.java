// Test commit from IntelliJ IDEA
package practice_2;

public class Main {
    public static void main() {

        Car car1 = new Car("Audi", 2020);
        car1.print();
        car1.setYear(2026);
        System.out.println("Марка автомобиля: " + car1.getBrand());
        System.out.println("Обновленный год выпуска: " + car1.getYear());
        System.out.println();

        Rectangle rectangle1 = new Rectangle(20,10);
        rectangle1.setWidth(15);
        System.out.println("Площадь прямоугольника = " + rectangle1.calculateArea());
        System.out.println();

        Book book1 = new Book("Ono", "Stephen King");
        book1.setAuthor("Stephen Edwin King");
        book1.printInfo();
        System.out.println();

        BankAccount bankAccount1 = new BankAccount("Gusev Artem", 1000000);
        bankAccount1.deposit(1000000.00);
        bankAccount1.withdraw(999999.00);
        bankAccount1.printBalance();
        System.out.println();

        Point point1 = new Point(10,10);
        point1.setX(11);
        point1.print();
        System.out.println();

        StudentGroup group1 = new StudentGroup("Отличники", 20);
        group1.setStudentCount(15);
        group1.printInfo();
        System.out.println();

        Circle circle1 = new Circle(10);
        circle1.setRadius(5);
        System.out.println("Длина окружности: " + circle1.calculateCircumference());
        System.out.println("Площадь окружности: " + circle1.calculateArea());
        System.out.println();

        Teacher teacher1 = new Teacher("Ivanov Ivan Ivanovich", "History");
        teacher1.setSubject("Fiz-ra");
        teacher1.printInfo();
        System.out.println();

        Product product1 = new Product("HP", 10000);
        product1.setPrice(11000);
        product1.applyDiscount(12000);
        System.out.println("Цена HP вместе со скидкой составляет: " + product1.getPrice());
        System.out.println();


        Laptop laptop1 = new Laptop("ASUS", 100000);
        laptop1.setPrice(90000);
        laptop1.printInfo();
    }
}

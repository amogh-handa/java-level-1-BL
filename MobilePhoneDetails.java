class Mobile {
    String brand;
    String model;
    int price;

    public Mobile(String brand, String model, int price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
    }
}
public class MobilePhoneDetails {
    public static void main(String[] args) {
        Mobile p1 = new Mobile("apple", "Iphone 15", 60000);
        Mobile p2 = new Mobile("Samsung", "S24", 70000);

        System.out.println("Phone1 Details :- ");
        p1.displayDetails();
        System.out.println("Phone2 Details :- ");
        p2.displayDetails();
    }
}

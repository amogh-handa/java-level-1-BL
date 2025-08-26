class Item {
    int itemCode;
    String itemName;
    int price;

    Item(int itemCode, String itemName, int price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }


    void displayDetails() {
        System.out.println("Item Code : " + itemCode);
        System.out.println("Item Name : " + itemName);
        System.out.println("Price : " + price);
    }
    int calculateTotalCost(int quantity) {
        return price * quantity;
    }
}

public class Inventory {
    public static void main(String[] args) {
        Item item1 = new Item(101, "Laptop", 55000);
        item1.displayDetails();

        int quantity = 3;
        int totalcost = item1.calculateTotalCost(quantity);
        System.out.println("Quantity : "+ quantity);
        System.out.println("Total Cost : " + totalcost);
    }
    
} 

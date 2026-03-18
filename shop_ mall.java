import java.util.Scanner;
import java.util.ArrayList;
//product class

class Product {

    int productId;
    String productName;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.productId = id;
        this.productName = name;
        this.price = price;
        this.quantity = quantity;
    }

    void displayProduct() {
        System.out.println(productId + " | " + productName + 
                           " | Price: " + price + 
                           " | Qty: " + quantity);
    }
}


//shop class

class Shop {

    int shopId;
    String shopName;
    ArrayList<Product> productList = new ArrayList<>();

    Shop(int id, String name) {
        shopId = id;
        shopName = name;
    }

    void addProduct(Product p) {
        productList.add(p);
        System.out.println("Product added successfully.");
    }

    void displayProducts() {

        if(productList.isEmpty()){
            System.out.println("No products available.");
            return;
        }

        for(Product p : productList){
            p.displayProduct();
        }
    }

    Product searchProduct(int id){

        for(Product p : productList){
            if(p.productId == id){
                return p;
            }
        }

        return null;
    }
}



//mall class

class Mall {

    String mallName;
    ArrayList<Shop> shops = new ArrayList<>();

    Mall(String name){
        mallName = name;
    }

    void addShop(Shop s){
        shops.add(s);
    }

    void displayShops(){

        if(shops.isEmpty()){
            System.out.println("No shops available.");
            return;
        }

        for(Shop s : shops){
            System.out.println("Shop ID: " + s.shopId +
                               " | Shop Name: " + s.shopName);
        }
    }

    Shop searchShop(int id){

        for(Shop s : shops){
            if(s.shopId == id){
                return s;
            }
        }

        return null;
    }
}


//billing

class Billing {

    void generateBill(Product p, int quantity){

        if(p == null){
            System.out.println("Product not found.");
            return;
        }

        if(p.quantity < quantity){
            System.out.println("Insufficient stock.");
            return;
        }

        double total = p.price * quantity;

        p.quantity -= quantity;

        System.out.println("\n----- BILL -----");
        System.out.println("Product: " + p.productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: " + p.price);
        System.out.println("Total Amount: " + total);
    }
}


// inventory tracker

class InventoryManager {

    void restock(Product p, int qty){

        if(p == null){
            System.out.println("Product not found.");
            return;
        }

        p.quantity += qty;

        System.out.println("Stock updated successfully.");
    }
}






// import java.util.Scanner;

// public class MallManagement {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         Mall mall = new Mall("City Mall");

//         Billing billing = new Billing();
//         InventoryManager inventory = new InventoryManager();

//         while(true){

//             System.out.println("\n===== MALL MANAGEMENT =====");
//             System.out.println("1 Add Shop");
//             System.out.println("2 View Shops");
//             System.out.println("3 Add Product to Shop");
//             System.out.println("4 View Products");
//             System.out.println("5 Purchase Product");
//             System.out.println("6 Exit");

//             int choice = sc.nextInt();

//             switch(choice){

//                 case 1:

//                     System.out.print("Enter Shop ID: ");
//                     int sid = sc.nextInt();

//                     sc.nextLine();

//                     System.out.print("Enter Shop Name: ");
//                     String sname = sc.nextLine();

//                     mall.addShop(new Shop(sid, sname));

//                     break;

//                 case 2:

//                     mall.displayShops();

//                     break;

//                 case 3:

//                     System.out.print("Enter Shop ID: ");
//                     sid = sc.nextInt();

//                     Shop shop = mall.searchShop(sid);

//                     if(shop == null){
//                         System.out.println("Shop not found.");
//                         break;
//                     }

//                     System.out.print("Product ID: ");
//                     int pid = sc.nextInt();

//                     sc.nextLine();

//                     System.out.print("Product Name: ");
//                     String pname = sc.nextLine();

//                     System.out.print("Price: ");
//                     double price = sc.nextDouble();

//                     System.out.print("Quantity: ");
//                     int qty = sc.nextInt();

//                     shop.addProduct(new Product(pid, pname, price, qty));

//                     break;

//                 case 4:

//                     System.out.print("Enter Shop ID: ");
//                     sid = sc.nextInt();

//                     shop = mall.searchShop(sid);

//                     if(shop != null)
//                         shop.displayProducts();
//                     else
//                         System.out.println("Shop not found.");

//                     break;

//                 case 5:

//                     System.out.print("Enter Shop ID: ");
//                     sid = sc.nextInt();

//                     shop = mall.searchShop(sid);

//                     if(shop == null){
//                         System.out.println("Shop not found.");
//                         break;
//                     }

//                     System.out.print("Enter Product ID: ");
//                     pid = sc.nextInt();

//                     Product product = shop.searchProduct(pid);

//                     System.out.print("Enter Quantity: ");
//                     qty = sc.nextInt();

//                     billing.generateBill(product, qty);

//                     break;

//                 case 6:

//                     System.exit(0);
//             }
//         }
//     }
// }


public class MallManagement {

    public static void main(String[] args) {

        Mall mall = new Mall("City Mall");

        Billing billing = new Billing();
        InventoryManager inventory = new InventoryManager();

        // Later this will launch UI
        System.out.println("Mall Management System Started");

    }
}
import model.Product;
import service.ProductService;

import java.util.Random;
import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        int choice=0;
        while (true) {
            System.out.println("enter choice for operation");
            System.out.println("1: Add product");
            System.out.println("2: Remove product");
            System.out.println("3: Display products");
            System.out.println("4: Update product");
            System.out.println("5: Get Product By ID");
            System.out.println("6: Exit");
            choice = sc.nextInt();
            Random random = new Random();
            boolean success = false;
            switch (choice) {
                case 1:
                    System.out.println("enter product ID");
                    int id = random.nextInt(10000);
                    System.out.println("enter the product name");
                    String name = sc.next();
                    System.out.println("enter the product price");
                    double price = sc.nextDouble();
                    System.out.println("enter the product description");
                    String quantity = sc.next();
                    Product product = new Product(id, name, price, quantity);
                    success = productService.addProduct(product);
                    if (success) {
                        System.out.println("Product added successfully");
                    } else {
                        System.out.println("Product not added successfully");
                    }
                    break;
                case 2:
                    System.out.println("enter product ID");
                    int idToBeRemoved = sc.nextInt();
                    success = productService.removeProduct(idToBeRemoved);
                    if (success) {
                        System.out.println("Product removed successfully");
                    } else {
                        System.out.println("Product not removed successfully");
                    }
                    break;
                case 3:
                    System.out.println(productService.getProducts());
                    break;
                case 4:
                    System.out.println("enter product ID");
                    int oldId = sc.nextInt();
                    System.out.println("enter the product name");
                    String newName = sc.next();
                    System.out.println("enter the product price");
                    double newPrice = sc.nextDouble();
                    System.out.println("enter the product description");
                    String newDesc = sc.next();
                    Product newProduct = new Product(oldId, newName, newPrice, newDesc);
                    success = productService.updateProduct(newProduct);
                    if (success) {
                        System.out.println("Product updated successfully");
                    }else{
                        System.out.println("Product not updated successfully");
                    }
                    break;
                case 5:
                    System.out.println("enter product ID");
                    int getId = sc.nextInt();
                    System.out.println(productService.getProduct(getId));
                    break;
                case 6:
                    exit(200);


            }
        }

        }
}
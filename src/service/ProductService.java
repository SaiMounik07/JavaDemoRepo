package service;

import model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductService {
    List<Product> products = new ArrayList<>();
    int a=1;

    public List<Product> getProducts() {
        return products;
    }
    public boolean addProduct(Product product) {
        return products.add(product);
    }
    public boolean removeProduct(int id) {
        int b=1;
        for (Product product : products) {
            if (product.getId() == id) {
                return products.remove(product);
            }
        }
        return false;
    }
    public Product getProduct(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
    public boolean updateProduct(Product updatedProduct) {
        for (Product product : products) {
            if (product.getId() == updatedProduct.getId()) {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                product.setDescription(updatedProduct.getDescription());
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
       FirstFor firstFor=new FirstFor();
       SecondFor secondFor=new SecondFor();
       Thread thread1=new Thread(firstFor);
       Thread thread2=new Thread(secondFor);
       thread1.setPriority(10);
       thread2.setPriority(8);
       thread1.start();
       thread2.start();
        System.out.println("first thread state: "+thread1.getName()+" "+thread1.getState()+" "+ thread1.getPriority());
        System.out.println("second thread state: "+thread2.getName()+" "+thread2.getState()+" "+ thread2.getPriority());
String s1="A";
String s2="B";
String s3="B";
s1.equals()
    }
}

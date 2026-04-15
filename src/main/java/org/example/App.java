package org.example;
import config.HibernateConfig;
import entity.Product;
import service.ProductService;
import service.serviceImpl.ProductServiceImpl;

public class App {
    public static void main(String[] args) {

        ProductService service = new ProductServiceImpl();
   // service.saveProduct(new Product("Apple", 5, 1.5));
//    service.saveProduct(new Product("orange", 8, 1.5));
//    service.saveProduct(new Product("banana", 4, 1.5));
//    service.saveProduct(new Product("Cucumber", 7, 1.5));
//    service.saveProduct(new Product("Peach", 9, 8787.5));
//    service.saveProduct(new Product("Potato", 9, 5454.5));
//    service.saveProduct(new Product("Carrot", 9, 6776.5));
//    service.saveProduct(new Product("Tomato", 9, 5666.5));
//        System.out.println("Продукт ийгиликтуу сакталды!");
      //  System.out.println(service.getProductById(1L));
        // System.out.println(HibernateConfig.getSession());
      //  service.updateProduct(1L, new Product("Banana", 10, 0.5));
          //service.deleteProduct(1L);
        //System.out.println(service.getProductsByCategory("Watermelon"));
            System.out.println(service.getProductsByPriceGreaterThan(4900.0));
    }
}



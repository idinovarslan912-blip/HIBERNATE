package repository;
import entity.Product;
import java.util.List;

public interface ProductRepository {
        void saveProduct(Product product);
        Product getProductById(Long id);
        void updateProduct(Long id, Product product);
        void deleteProduct(Product product);
        List<Product> getProductsByCategory(String category);
        List<Product> getProductsByPriceGreaterThan (double price);





}

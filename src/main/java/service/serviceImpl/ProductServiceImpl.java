package service.serviceImpl;

import entity.Product;
import repository.ProductRepository;
import repository.repositoryImpl.ProductRepositoryImpl;
import service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    ProductRepository productRepository = new ProductRepositoryImpl();


    @Override
    public void saveProduct(Product product) {
     productRepository.saveProduct(product);

    }
    @Override
    public Product getProductById(Long id) {
        return productRepository.getProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return null;
    }

    @Override
    public void updateProduct(Long id, Product product) {
        productRepository.updateProduct( id, product);

    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteProduct(productRepository.getProductById(id));
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.getProductsByCategory(category);
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(double price) {
        return productRepository.getProductsByPriceGreaterThan(price);
    }
}

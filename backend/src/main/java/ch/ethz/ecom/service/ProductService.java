package ch.ethz.ecom.service;

import ch.ethz.ecom.exceptions.ProductNotFoundException;
import ch.ethz.ecom.model.Product;
import ch.ethz.ecom.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    public List<Product> getProducts() {
        return repository.findAll();
    }

    public Product getProduct(int id) {
        return repository.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getName());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repository.save(product);
    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        if(repository.existsById(id)){
            product.setImageData(imageFile.getBytes());
            product.setImageName(imageFile.getName());
            product.setImageType(imageFile.getContentType());
            return repository.save(product);
        }
        return null;
    }

    public void deleteProduct(int id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ProductNotFoundException("Product with ID " + id + " not found");
        }
    }

    public List<Product> searchProducts(String keyword) {
        System.out.println("Searching for: " + keyword);
        return repository.searchProducts(keyword);
    }
}

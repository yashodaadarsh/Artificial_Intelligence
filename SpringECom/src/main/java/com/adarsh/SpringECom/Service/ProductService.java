package com.adarsh.SpringECom.Service;

import com.adarsh.SpringECom.Model.Product;
import com.adarsh.SpringECom.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProduct( int id ) {
        return repo.findById(id).orElse(new Product(-1) );
    }

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName( image.getOriginalFilename() );
        product.setImageType( image.getContentType() );
        product.setImageData( image.getBytes() );
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String name) {
        return repo.searchProducts(name);
    }
}

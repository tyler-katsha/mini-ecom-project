package com.tyler.ecomproject.service;

import com.tyler.ecomproject.dao.ProductDao;
import com.tyler.ecomproject.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private final ProductDao productDao;

    @Autowired
    public ProductService(ProductDao productDao){
        this.productDao = productDao;
    }
    public List<Product> getProducts() {
        return productDao.findAll();
    }

    public Product getProductById(int id) {
        return productDao.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {

        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productDao.save(product);

    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {

        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productDao.save(product);
    }

    public void deleteProduct(int id) {
        productDao.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return productDao.searchProducts(keyword);
    }
}

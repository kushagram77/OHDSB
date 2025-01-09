package com.yash.ohsb.service;




import com.yash.ohsb.domain.Product;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductByid(int id);

    Product addProduct(Product product, MultipartFile imageFile) throws IOException;

    Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException;

    void deleteproduct(int id);

    List<Product> searchProducts(String keyword);
}

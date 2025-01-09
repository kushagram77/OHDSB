package com.yash.ohsb.serviceimpl;




import com.yash.ohsb.domain.Product;
import com.yash.ohsb.repository.ProductRepository;
import com.yash.ohsb.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@Service// indicate that a class belongs to service layer.used only with classes
public class ProductServiceImpl implements ProductService {
    //@Autowired   field injection...not recommended
    //bz classes have tight coupling with DI container and cannot be used outside of it
    ProductRepository repo;

    //@Autowired in constructor injection is needed only when there are multiple constructors,else you can skip this
    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;//constructor injection
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public Product getProductByid(int id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("Product does not exist"));
    }

    @Override
    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }

    @Override
    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageData(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        return repo.save(product);

    }

    @Override
    public void deleteproduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword){
        return repo.searchProducts(keyword);
    }
}


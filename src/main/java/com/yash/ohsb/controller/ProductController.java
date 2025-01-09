package com.yash.ohsb.controller;





import com.yash.ohsb.domain.Product;
import com.yash.ohsb.service.ProductService;
import com.yash.ohsb.serviceimpl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")//to solve CORS error(Cross origin server side error).Happens when connecting 2 different ports
@RequestMapping("/api") //class level
public class ProductController {
    //@Autowired   field injection...not recommended
    //bz classes have tight coupling with DI container and cannot be used outside of it
    ProductService service;
    @Autowired//not mandatory when only 1 constructor
    public ProductController(ProductServiceImpl service) {
        this.service = service;//constructor injection
    }

    @GetMapping
    public String test() {
        return "working products api";
    }

    @GetMapping("/products")//method level
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id ){
        Product product=service.getProductByid(id);
        if(product!=null)
            return new ResponseEntity<>(service.getProductByid(id),HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/product")
    public  ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        try {
            Product product1 = service.addProduct(product, imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte []> getImageByProductId(@PathVariable int productId){
        Product product=service.getProductByid(productId);
        byte []imageFile=product.getImageData();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile) throws IOException {
        Product updatedproduct=null;
        try{
            System.out.println("Update called !");

            updatedproduct=service.updateProduct(id,product,imageFile);
        }
        catch(IOException e){
            throw new RuntimeException(e);
        }
        if(updatedproduct!=null){
            return new ResponseEntity<>("Product Updated",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Can not Update Product",HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product=service.getProductByid(id);
        if(product!=null) {
            service.deleteproduct(id);
            return  new ResponseEntity<>("Product Deleted!",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("product not found",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(String keyword){
        List<Product> productList=service.searchProducts(keyword);
        return new ResponseEntity<>(productList,HttpStatus.OK);

    }


}


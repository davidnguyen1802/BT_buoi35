package com.Cybersoft.SpringBootEx2.Controller;

import com.Cybersoft.SpringBootEx2.Entity.Categories;
import com.Cybersoft.SpringBootEx2.Entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @GetMapping("")
    public ResponseEntity<?> getProducts() {
        Product product1 = new Product();
        product1.setName("Tai nghe Bluetooth");
        product1.setPrice(3090999);
        product1.setImage("tainghe.jpg");
        product1.setInfo(List.of("Smember giảm giá 93.000đ", "Không phí chuyển đổi trả góp 0%"));

        Product product2 = new Product();
        product2.setName("Loa Bluetooth");
        product2.setPrice(1990000);
        product2.setImage("loa.jpg");
        product2.setInfo(List.of("Giảm giá 100.000đ", "Miễn phí vận chuyển"));

        Categories categories1 = new Categories();
        categories1.setName("Âm thanh");
        categories1.setProduct(List.of(product1, product2));

        Product product3 = new Product();
        product3.setName("Đồng hồ thông minh");
        product3.setPrice(9999000);
        product3.setImage("dongho.jpg");
        product3.setInfo(List.of("Giảm giá 50.000đ", "Miễn phí vận chuyển"));

        Categories categories2 = new Categories();
        categories2.setName("Đồng hồ");
        categories2.setProduct(List.of(product3));

        return ResponseEntity.ok(List.of(categories1, categories2));
    }
}

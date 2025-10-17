package com.example.Authentication.Controller;

import com.example.Authentication.Entities.Admin;
import com.example.Authentication.Entities.Order;
import com.example.Authentication.Entities.Product;
import com.example.Authentication.Repositories.AdminRepository;
import com.example.Authentication.Repositories.OrderRepository;
import com.example.Authentication.Repositories.ProductRepository;
import com.example.Authentication.Service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/signup")
    public Map<String,String> signup(@RequestBody Admin request){
        if(adminRepository.findByEmail(request.email).isPresent()){
            throw new RuntimeException("Email already exists");
        }
        Admin admin = new Admin();
        admin.email = request.email;
        admin.name = request.name;
        admin.password = passwordEncoder.encode(request.password);
        adminRepository.save(admin);

        String token = jwtService.generateToken(admin.email);
        return Map.of(
                "token", token,
                "username", admin.name
        );
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Admin request){
        Admin admin = adminRepository.findByEmail(request.email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        if(!passwordEncoder.matches(request.password, admin.password)){
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtService.generateToken(admin.email);
        return Map.of("token", token);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.name = product.name;
        existing.description = product.description;
        existing.price = product.price;
        existing.stock = product.stock;
        return productRepository.save(existing);
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return "Product deleted successfully";
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}

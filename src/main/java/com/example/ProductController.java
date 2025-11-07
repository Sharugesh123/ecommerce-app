package com.example;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @PostMapping
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // ✅ FIXED: remove "/products"
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
    
    @PutMapping("/{id}")
    public Product update(@RequestBody Product p, @PathVariable Long id) {
        Product exist = repo.findById(id).orElse(null);
        exist.setName(p.getName());
        exist.setCategory(p.getCategory());
        exist.setDescription(p.getDescription());
        exist.setPrice(p.getPrice());
        return repo.save(exist);
    }

    @GetMapping("/search/{name}")
    public List<Product> searchByName(@PathVariable String name) {
    	return repo.findByName(name);
    }

    @GetMapping("/category/{category}")
    public List<Product> searchByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }


}

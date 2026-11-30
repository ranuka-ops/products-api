package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    // Temporary fix: Jackson cannot build an abstract Product class from JSON.
    @PostMapping
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    //@GetMapping("/{id}")
    //public Product getById(@PathVariable Long id){
    //    return new PhysicalProduct(id, "Laptop",999.99);
    //}

    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @GetMapping("search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @GetMapping("summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}

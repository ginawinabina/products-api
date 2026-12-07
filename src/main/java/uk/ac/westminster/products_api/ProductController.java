package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation (summary = "Get all products",
                description = "Returns every product in the catalogue.")
    @GetMapping
    public List<Product> getAllProducts() {
        return service.findAll();
    }

    @Operation (summary = "Get a product by ID",
                description = "Returns one product. Responds 404 Not Found "
                            + "if no product has this id.")

    @GetMapping ("/{id}")
    public Product getById (@PathVariable Long id) {
        return service.findById(id);
    }

    @Autowired
    private ProductService productService;

    @GetMapping("/products/{id}")
    public Product getProductById (@PathVariable Long id) {
        return productService.getProductById(id) .orElse(null);
    }


    @PostMapping
    public Product addProduct(@RequestBody Product product) {return service.addProduct(product);}

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}

package com.example.productcatalogsystem.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.productcatalogsystem.models.Product;
import com.example.productcatalogsystem.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/index")
    public String home() {
        return "index"; // index.html
    }

    // Show Add Product Form
    @GetMapping("/add")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product()); // bind form
        return "add-product"; // add-product.html
    }

    // Save Product
    @PostMapping("/add")
    public String saveProduct(@ModelAttribute Product product) {
        productService.saveProduct(product);
        return "redirect:/add"; // redirect to list page
    }

    // Display all products
    @GetMapping("/displayAll")
    public String displayProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "display-product"; // display-product.html
    }
}

package ma.ensah.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import ma.ensah.model.Product;
import ma.ensah.service.ProductService;
import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @RequestMapping(value = {"/listProduits", "/dashboard"})
    public String list(Model model) {
        model.addAttribute("listeProduits", productService.getAllProducts());
        return "dashboard"; // Maps to /Pages/dashboard.jsp
    }

    @PostMapping("/addProduit")
    public String add(@RequestParam String nom, @RequestParam String description, @RequestParam double prix) {
        productService.addProduct(new Product(null, nom, description, prix));
        return "redirect:listProduits";
    }

    @GetMapping("/deleteProduit")
    public String delete(@RequestParam Long id) {
        productService.deleteProduct(id);
        return "redirect:listProduits";
    }

    @GetMapping("/editProduit")
    public String edit(@RequestParam Long id, Model model) {
        model.addAttribute("productEdit", productService.getProduct(id));
        model.addAttribute("listeProduits", productService.getAllProducts());
        return "dashboard";
    }

    @PostMapping("/updateProduit")
    public String update(@RequestParam Long id, @RequestParam String nom, 
                         @RequestParam String description, @RequestParam double prix) {
        productService.updateProduct(new Product(id, nom, description, prix));
        return "redirect:listProduits";
    }
}
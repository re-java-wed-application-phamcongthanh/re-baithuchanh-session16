package com.example.baithuchanhsession16.controller;

import com.example.baithuchanhsession16.dto.ProductSearchDTO;
import com.example.baithuchanhsession16.entity.Product;
import com.example.baithuchanhsession16.service.CategoryService;
import com.example.baithuchanhsession16.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/")
    public String index(Model model, 
                        @RequestParam(defaultValue = "0") int page,
                        @ModelAttribute("searchDTO") ProductSearchDTO searchDTO) {
        
        Page<Product> productPage = productService.search(searchDTO, PageRequest.of(page, 8));
        
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("categories", categoryService.findAll());
        
        return "client/index";
    }
}

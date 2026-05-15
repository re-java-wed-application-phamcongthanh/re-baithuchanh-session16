package com.example.baithuchanhsession16.controller;

import com.example.baithuchanhsession16.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/dashboard")
@RequiredArgsConstructor
public class AdminDashboardController {
    private final OrderService orderService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalRevenue", orderService.getTotalRevenue());
        model.addAttribute("top5Products", orderService.getTop5BestSellers());
        return "admin/dashboard";
    }
}

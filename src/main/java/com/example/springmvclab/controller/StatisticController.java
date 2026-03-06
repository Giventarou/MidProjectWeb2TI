package com.example.springmvclab.controller;

import com.example.springmvclab.model.Product;
import com.example.springmvclab.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;

@Controller
public class StatisticController { // Tambahkan public

    private final ProductService productService;

    public StatisticController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        // 1. Total semua produk
        model.addAttribute("totalProducts", productService.findAll().size());

        // 2. Total produk per kategori (Map)
        model.addAttribute("categoryCounts", productService.getProductCountByCategory());

        // 3. Produk termahal
        productService.getMostExpensive().ifPresent(p -> model.addAttribute("expensive", p));

        // 4. Produk termurah (Sudah diperbaiki panggil getCheapest)
        productService.getCheapest().ifPresent(p -> model.addAttribute("cheapest", p));

        // 5. Rata-rata harga semua produk
        model.addAttribute("avgPrice", productService.getAveragePrice());

        // 6. Jumlah produk dengan stok < 20
        model.addAttribute("lowStock", productService.getLowStockCount());

        return "statistics";
    }
}
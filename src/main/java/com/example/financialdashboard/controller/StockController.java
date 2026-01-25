package com.example.financialdashboard.controller;
import com.example.financialdashboard.service.StockService;

import com.example.financialdashboard.dto.StockResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")

@RequestMapping("/api/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/{symbol}")
public StockResponse getStock(@PathVariable String symbol) {
    return stockService.getStockInfo(symbol);
}


}

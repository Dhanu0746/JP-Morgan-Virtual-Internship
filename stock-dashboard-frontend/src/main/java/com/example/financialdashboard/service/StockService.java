package com.example.financialdashboard.service;

import com.example.financialdashboard.dto.StockResponse;
import com.example.financialdashboard.exception.StockApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.cache.annotation.Cacheable;

import java.util.Map;

@Service
public class StockService {

    @Value("${alphavantage.api.key}")
    private String apiKey;

    @Value("${alphavantage.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

   @SuppressWarnings("unchecked")
   @Cacheable(value = "stocks", key = "#symbol")
public StockResponse getStockInfo(String symbol) {
        System.out.println("Calling Alpha Vantage API for: " + symbol);


    String url = baseUrl +
            "?function=GLOBAL_QUOTE" +
            "&symbol=" + symbol +
            "&apikey=" + apiKey;

    Map<String, Object> response =
            restTemplate.getForObject(url, Map.class);

    if (response == null || !response.containsKey("Global Quote")) {
        throw new StockApiException("Invalid stock symbol or API limit exceeded");
    }

    Map<String, String> quote =
            (Map<String, String>) response.get("Global Quote");

    if (quote.isEmpty()) {
        throw new StockApiException("No data found for stock: " + symbol);
    }

    double price = Double.parseDouble(quote.get("05. price"));
    double previousClose = Double.parseDouble(quote.get("08. previous close"));

    double change = price - previousClose;
    double changePercent = (change / previousClose) * 100;

    String formattedChange = String.format("%+.2f", change);
    String formattedPercent = String.format("%+.2f%%", changePercent);

    return new StockResponse(
            symbol,
            String.format("%.4f", price),
            String.format("%.4f", previousClose),
            formattedChange,
            formattedPercent,
            quote.get("07. latest trading day")
    );
}



}

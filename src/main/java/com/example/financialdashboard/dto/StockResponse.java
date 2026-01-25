package com.example.financialdashboard.dto;

public class StockResponse {

    private String symbol;
    private String price;
    private String previousClose;
    private String change;
    private String changePercent;
    private String lastUpdated;

    public StockResponse(String symbol, String price, String previousClose,
                         String change, String changePercent, String lastUpdated) {
        this.symbol = symbol;
        this.price = price;
        this.previousClose = previousClose;
        this.change = change;
        this.changePercent = changePercent;
        this.lastUpdated = lastUpdated;
    }

    public String getSymbol() { return symbol; }
    public String getPrice() { return price; }
    public String getPreviousClose() { return previousClose; }
    public String getChange() { return change; }
    public String getChangePercent() { return changePercent; }
    public String getLastUpdated() { return lastUpdated; }
}

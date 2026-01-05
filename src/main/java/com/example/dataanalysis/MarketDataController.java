package com.example.dataanalysis;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/v1/market-data")
public class MarketDataController {

    private final MarketDataService marketDataService;
    private final MarketDataIngestService ingestService;

    public MarketDataController(MarketDataService marketDataService, MarketDataIngestService ingestService) {
        this.marketDataService = marketDataService;
        this.ingestService = ingestService;
    }

    @GetMapping
    public List<MarketData> getData() {
        return marketDataService.getMarketData();
    }

    @PostMapping
    public void addNewMarketData(@RequestBody MarketData marketData) {
        marketDataService.insertMarketData(marketData);
    }

    @PostMapping("/ingest/alphavantage/daily")
    public String ingestDaily(@RequestParam String symbol) {
        int inserted = ingestService.ingestAlphaVantageDaily(symbol);
        return "Inserted rows: " + inserted;
    }
}

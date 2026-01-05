package com.example.dataanalysis;

import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Service;

@Service
public class MarketDataService {

    private final MarketDataRepository marketDataRepository;

    public MarketDataService(MarketDataRepository marketDataRepository) {
        this.marketDataRepository = marketDataRepository;
    }

    public List<MarketData> getMarketData() {
        return marketDataRepository.findAll();
    }

    public void insertMarketData(MarketData marketData) {
        marketDataRepository.save(marketData);
    }
}

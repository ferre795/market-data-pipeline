package com.example.dataanalysis;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

@Service
public class MarketDataIngestService {

    private final AlphaVantageClient client;
    private final MarketDataRepository repo;

    public MarketDataIngestService(AlphaVantageClient client, MarketDataRepository repo) {
        this.client = client;
        this.repo = repo;
    }

    public int ingestAlphaVantageDaily(String symbol) {
        JsonNode root = client.fetchDaily(symbol);

        // Alpha Vantage returns errors/limits in different fields
        if (root.has("Error Message")) {
            throw new IllegalArgumentException(root.get("Error Message").asText());
        }
        if (root.has("Note")) { // rate limit message
            throw new IllegalStateException(root.get("Note").asText());
        }

        JsonNode series = root.get("Time Series (Daily)");
        if (series == null || series.isNull()) {
            throw new IllegalStateException("Missing 'Time Series (Daily)' in response.");
        }

        int inserted = 0;

        // Iterate through date keys (e.g., "2026-01-03")
        var fields = series.fields();
        while (fields.hasNext()) {
            var entry = fields.next();
            String dateStr = entry.getKey();
            JsonNode candle = entry.getValue();

            MarketData md = new MarketData();
            md.setSource("ALPHAVANTAGE");
            md.setSymbol(symbol);
            md.setAssetClass("EQUITY");
            md.setDataType("CANDLE");
            md.setTimeFrame("1d");

            // FAST: keep your current String timeStamp field
            // Better later: change to Instant in entity
            Instant ts = LocalDate
                    .parse(dateStr)
                    .atStartOfDay(ZoneOffset.UTC)
                    .toInstant();

            md.setTimeStamp(ts);


            md.setOpen(new BigDecimal(candle.get("1. open").asText()));
            md.setHigh(new BigDecimal(candle.get("2. high").asText()));
            md.setLow(new BigDecimal(candle.get("3. low").asText()));
            md.setClose(new BigDecimal(candle.get("4. close").asText()));
            md.setVolume(new BigDecimal(candle.get("5. volume").asText()));

            repo.save(md);
            inserted++;
        }

        return inserted;
    }
}

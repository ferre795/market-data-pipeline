package com.example.dataanalysis;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class MarketData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String source;
    private String symbol;
    private String assetClass;
    private String dataType;
    private String timeFrame;
    private Instant timeStamp;

    @Column(precision = 19, scale = 8)
    private BigDecimal open;

    @Column(precision = 19, scale = 8)
    private BigDecimal high;

    @Column(precision = 19, scale = 8)
    private BigDecimal low;

    @Column(precision = 19, scale = 8)
    private BigDecimal close;

    @Column(precision = 28, scale = 8)
    private BigDecimal volume;

    @Column(nullable = false)
    private Instant ingestedAt;

    @PrePersist
    void onInsert() {
        if (ingestedAt == null) ingestedAt = Instant.now();
    }

    public MarketData() {
    }

    public MarketData(Long id, Instant ingestedAt, String source, String symbol, String assetClass, String dataType, String timeFrame, Instant timeStamp, BigDecimal open, BigDecimal high, BigDecimal low, BigDecimal close, BigDecimal volume) {
        this.id = id;
        this.ingestedAt = ingestedAt;
        this.source = source;
        this.symbol = symbol;
        this.assetClass = assetClass;
        this.dataType = dataType;
        this.timeFrame = timeFrame;
        this.timeStamp = timeStamp;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.volume = volume;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getAssetClass() {
        return assetClass;
    }

    public void setAssetClass(String assetClass) {
        this.assetClass = assetClass;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(String timeFrame) {
        this.timeFrame = timeFrame;
    }

    public Instant getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Instant timeStamp) {
        this.timeStamp = timeStamp;
    }

    public BigDecimal getOpen() {
        return open;
    }

    public void setOpen(BigDecimal open) {
        this.open = open;
    }

    public BigDecimal getHigh() {
        return high;
    }

    public void setHigh(BigDecimal high) {
        this.high = high;
    }

    public BigDecimal getLow() {
        return low;
    }

    public void setLow(BigDecimal low) {
        this.low = low;
    }

    public BigDecimal getClose() {
        return close;
    }

    public void setClose(BigDecimal close) {
        this.close = close;
    }

    public BigDecimal getVolume() {
        return volume;
    }

    public void setVolume(BigDecimal volume) {
        this.volume = volume;
    }

    public Instant getIngestedAt() {
        return ingestedAt;
    }

    public void setIngestedAt(Instant ingestedAt) {
        this.ingestedAt = ingestedAt;
    }
}

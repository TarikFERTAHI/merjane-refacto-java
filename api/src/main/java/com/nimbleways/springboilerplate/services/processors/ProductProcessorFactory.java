package com.nimbleways.springboilerplate.services.processors;

import org.springframework.stereotype.Component;


@Component
public class ProductProcessorFactory {

    private final NormalProductProcessor normalProcessor;
    private final SeasonalProductProcessor seasonalProcessor;
    private final ExpirableProductProcessor expirableProcessor;

    public ProductProcessorFactory(NormalProductProcessor normalProcessor,
                                   SeasonalProductProcessor seasonalProcessor,
                                   ExpirableProductProcessor expirableProcessor) {
        this.normalProcessor = normalProcessor;
        this.seasonalProcessor = seasonalProcessor;
        this.expirableProcessor = expirableProcessor;
    }

    public ProductProcessor getProcessor(String type) {
        return switch (type) {
            case "NORMAL" -> normalProcessor;
            case "SEASONAL" -> seasonalProcessor;
            case "EXPIRABLE" -> expirableProcessor;
            default -> throw new IllegalArgumentException("Unknown product type: " + type);
        };
    }
}
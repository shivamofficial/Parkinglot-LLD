package factory;

import enumpack.PricingStrategyType;
import strategy.pricing.EventBasedPricing;
import strategy.pricing.PricingStrategy;
import strategy.pricing.TimeBasedPricing;

import static enumpack.PricingStrategyType.EVENT_BASED;
import static enumpack.PricingStrategyType.TIME_BASED;

public class PricingStrategyFactory {
    public static PricingStrategy get(PricingStrategyType type) {
        return switch (type) {
            case TIME_BASED -> new TimeBasedPricing();
            case EVENT_BASED -> new EventBasedPricing();
        };
    }
}
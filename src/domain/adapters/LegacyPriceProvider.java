package src.domain.adapters;

import src.domain.models.Coffee;

public interface LegacyPriceProvider {
    String getPriceInUSD(Coffee coffee);
}
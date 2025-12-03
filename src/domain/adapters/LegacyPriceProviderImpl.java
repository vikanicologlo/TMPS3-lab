package src.domain.adapters;

import src.domain.models.Coffee;
import java.util.Locale;

public class LegacyPriceProviderImpl implements LegacyPriceProvider {
    @Override
    public String getPriceInUSD(Coffee coffee) {
        return "$" + String.format(Locale.US, "%.2f", coffee.getPrice());
    }
}

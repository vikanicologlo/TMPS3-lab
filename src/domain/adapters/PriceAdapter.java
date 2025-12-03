// filepath: /Users/viktorianicologlo/Downloads/TMPS3-master/src/domain/adapters/PriceAdapter.java
package src.domain.adapters;

import src.domain.models.Coffee;

/**
 * Adapter Pattern: преобразует строковую цену из legacy-источника в числовой формат (double).
 */
public class PriceAdapter {
    private final LegacyPriceProvider legacyProvider;

    public PriceAdapter(LegacyPriceProvider legacyProvider) {
        this.legacyProvider = legacyProvider;
    }

    /**
     * Получает цену из legacy-провайдера (например, "$3.50") и конвертирует в double (3.50).
     */
    public double adaptPrice(Coffee coffee) {
        String legacyPrice = legacyProvider.getPriceInUSD(coffee);
        if (legacyPrice == null || legacyPrice.isEmpty()) {
            return 0.0;
        }
        // Сначала нормализуем запятую в точку (на случай локалей типа "$4,25")
        String normalized = legacyPrice.replace(',', '.');
        // Удаляем все, кроме цифр, точки и минуса, затем парсим
        normalized = normalized.replaceAll("[^0-9.\\-]", "");
        try {
            return Double.parseDouble(normalized);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}

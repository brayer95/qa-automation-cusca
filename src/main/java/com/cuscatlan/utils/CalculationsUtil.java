package com.cuscatlan.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculationsUtil {

    /**
     * Calculamos el monto total a pagar para una compra dada la cantidad y precio unitario.
     * Formula: (monto_producto * cantidad) + shipping ($7)
     * @param unitPrice
     * @param quantity 
     * @param shippingCost
     * @return
     */
    public static double calculateTotalPrice(double unitPrice, int quantity, double shippingCost) {
        BigDecimal priceBD = BigDecimal.valueOf(unitPrice);
        BigDecimal qtyBD = BigDecimal.valueOf(quantity);
        BigDecimal shippingBD = BigDecimal.valueOf(shippingCost);

        BigDecimal subtotal = priceBD.multiply(qtyBD);
        BigDecimal total = subtotal.add(shippingBD);

        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Convertir cadena de texto de precio ej: "$25.00" a valor numérico double.
     * @param priceText
     * @return
     */
    public static double parsePriceString(String priceText) {
        if (priceText == null || priceText.trim().isEmpty()) {
            return 0.0;
        }
        // Remover caracteres no numericos excepto punto decimal
        String cleanPrice = priceText.replaceAll("[^0-9.]", "").trim();
        return Double.parseDouble(cleanPrice);
    }
}

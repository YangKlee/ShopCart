package com.ecommerce.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Utility for formatting currency values in Vietnamese Dong (VND).
 */
public final class CurrencyFormatter {

    private static final DecimalFormat FORMATTER;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ROOT);
        symbols.setGroupingSeparator('.');
        FORMATTER = new DecimalFormat("#,###", symbols);
    }

    private CurrencyFormatter() {
    }

    /**
     * Formats an amount as VND (e.g. 950000 -> "950.000 VND").
     *
     * @param amount monetary value to format
     * @return formatted currency string
     */
    public static String format(double amount) {
        return FORMATTER.format(amount) + " VND";
    }
}

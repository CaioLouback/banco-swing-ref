package com.caiolouback.banco.tela;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Formatos {

    public static String dinheiro(BigDecimal valor) {
        Locale brasil = Locale.of("pt", "BR");
        return NumberFormat.getCurrencyInstance(brasil).format(valor);
    }
}
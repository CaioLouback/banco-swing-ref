package com.caiolouback.banco.tela;

import com.caiolouback.banco.modelo.excecao.ValorInvalidoException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Formatos {

    public static String dinheiro(BigDecimal valor) {
        Locale brasil = Locale.of("pt", "BR");
        return NumberFormat.getCurrencyInstance(brasil).format(valor);
    }
    
    public static BigDecimal lerDinheiro(String texto) {
        String limpo = texto.trim();

        if (!limpo.matches("\\d+(,\\d{1,2})?")) {
            throw new ValorInvalidoException();
        }

        return new BigDecimal(limpo.replace(",", "."));
    }
}
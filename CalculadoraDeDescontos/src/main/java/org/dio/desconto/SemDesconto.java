package org.dio.desconto;

import org.dio.model.Pedido;

import java.math.BigDecimal;

public class SemDesconto extends Desconto {
    public SemDesconto() { super(null); } // Fim da cadeia

    @Override
    public BigDecimal calcular(Pedido pedido) {
        return BigDecimal.ZERO;
    }
}
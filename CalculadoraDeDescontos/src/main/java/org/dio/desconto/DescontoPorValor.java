package org.dio.desconto;

import org.dio.model.Pedido;

import java.math.BigDecimal;

public class DescontoPorValor extends Desconto {
    public DescontoPorValor(Desconto proximo) { super(proximo); }

    @Override
    public BigDecimal calcular(Pedido pedido) {
        if (pedido.getValorTotal().compareTo(new BigDecimal("1000.00")) > 0) {
            return pedido.getValorTotal().multiply(new BigDecimal("0.05"));
        }
        return proximo.calcular(pedido);
    }
}
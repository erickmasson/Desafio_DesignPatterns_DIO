package org.dio.desconto;

import org.dio.model.Pedido;

import java.math.BigDecimal;

public class DescontoPorItens extends Desconto {
    public DescontoPorItens(Desconto proximo) { super(proximo); }

    @Override
    public BigDecimal calcular(Pedido pedido) {
        if (pedido.getQuantidadeItens() > 5) {
            return pedido.getValorTotal().multiply(new BigDecimal("0.10"));
        }
        return proximo.calcular(pedido);
    }
}
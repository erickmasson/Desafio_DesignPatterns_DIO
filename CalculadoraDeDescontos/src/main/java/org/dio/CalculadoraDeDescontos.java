package org.dio;

import org.dio.desconto.Desconto;
import org.dio.desconto.DescontoPorItens;
import org.dio.desconto.DescontoPorValor;
import org.dio.desconto.SemDesconto;
import org.dio.model.Pedido;

import java.math.BigDecimal;

public class CalculadoraDeDescontos {
    public BigDecimal calcular(Pedido pedido) {
        // Montando a cadeia de trás para frente
        Desconto cadeiaDeDescontos = new DescontoPorItens(
                new DescontoPorValor(
                        new SemDesconto()));

        return cadeiaDeDescontos.calcular(pedido);
    }
}
package org.dio;

import org.dio.model.Pedido;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CalculadoraDeDescontos calculadora = new CalculadoraDeDescontos();

        // Cenário 1: Mais de 5 itens (Deve aplicar 10% de desconto)
        Pedido pedido1 = new Pedido(6, new BigDecimal("500.00"));
        System.out.println("Desconto Pedido 1: R$ " + calculadora.calcular(pedido1)); // R$ 50.00

        // Cenário 2: Valor maior que 1000 (Deve aplicar 5% de desconto)
        Pedido pedido2 = new Pedido(2, new BigDecimal("1200.00"));
        System.out.println("Desconto Pedido 2: R$ " + calculadora.calcular(pedido2)); // R$ 60.00

        // Cenário 3: Não atinge nenhum critério (Desconto zero)
        Pedido pedido3 = new Pedido(2, new BigDecimal("200.00"));
        System.out.println("Desconto Pedido 3: R$ " + calculadora.calcular(pedido3)); // R$ 0.00
    }
}
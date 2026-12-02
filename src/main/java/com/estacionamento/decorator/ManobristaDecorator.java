package com.estacionamento.decorator;

import java.util.Locale;

public class ManobristaDecorator extends ServicoDecorator {

    public static final double VALOR_PADRAO = 20.0;
    private static final Locale LOCALE_PT_BR = Locale.forLanguageTag("pt-BR");

    private final double valorManobrista;

    public ManobristaDecorator(ServicoPermanencia servicoDecorado) {
        this(servicoDecorado, VALOR_PADRAO);
    }

    public ManobristaDecorator(ServicoPermanencia servicoDecorado, double valorManobrista) {
        super(servicoDecorado);
        if (valorManobrista < 0) {
            throw new IllegalArgumentException("O valor do manobrista nao pode ser negativo.");
        }
        this.valorManobrista = valorManobrista;
    }

    @Override
    public double calcularValor() {
        return super.calcularValor() + valorManobrista;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + String.format(LOCALE_PT_BR, " + Manobrista (R$ %.2f)", valorManobrista);
    }

    public double getValorManobrista() {
        return valorManobrista;
    }
}

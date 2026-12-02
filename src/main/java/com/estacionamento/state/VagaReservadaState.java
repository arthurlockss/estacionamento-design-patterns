package com.estacionamento.state;

import com.estacionamento.model.Vaga;
import com.estacionamento.model.Veiculo;

/**
 * Estado "Reservada": a vaga aceita ocupação apenas pelo veículo reservado,
 * permite cancelamento da reserva via liberação e rejeita nova reserva.
 */
public class VagaReservadaState implements EstadoVaga {

    @Override
    public void ocupar(Vaga vaga, Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("O veiculo nao pode ser nulo.");
        }
        Veiculo reservado = vaga.getVeiculoReservado();
        String placaReservada = (reservado != null) ? reservado.getPlaca() : null;
        String placaVeiculo = veiculo.getPlaca();
        boolean mesmaPlaca = placaReservada != null
                && placaVeiculo != null
                && placaReservada.equalsIgnoreCase(placaVeiculo);

        if (!mesmaPlaca) {
            throw new IllegalStateException(
                    "Vaga #" + vaga.getNumero() + " esta reservada para " + reservado
                            + " e nao pode ser ocupada por " + veiculo + ".");
        }

        vaga.setVeiculoReservado(null);
        vaga.setVeiculoAtual(veiculo);
        vaga.setEstado(new VagaOcupadaState());
    }

    @Override
    public void liberar(Vaga vaga) {
        vaga.setVeiculoReservado(null);
        vaga.setEstado(new VagaLivreState());
    }

    @Override
    public void reservar(Vaga vaga, Veiculo veiculo) {
        throw new IllegalStateException(
                "Vaga #" + vaga.getNumero() + " ja esta reservada para " + vaga.getVeiculoReservado() + ".");
    }

    @Override
    public String getNome() {
        return "Reservada";
    }
}

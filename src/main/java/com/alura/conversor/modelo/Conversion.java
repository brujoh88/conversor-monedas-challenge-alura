package com.alura.conversor.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Conversion(
        String monedaBase,
        String monedaDestino,
        double valorOriginal,
        double valorConvertido,
        double tasaCambio,
        LocalDateTime fechaHora
) {
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] %.2f [%s] =>> %.2f [%s] | Tasa: %.4f",
                fechaHora.format(formatter), valorOriginal, monedaBase,
                valorConvertido, monedaDestino, tasaCambio);
    }
}

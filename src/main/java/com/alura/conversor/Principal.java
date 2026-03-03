package com.alura.conversor;

import com.alura.conversor.modelo.Conversion;
import com.alura.conversor.modelo.Moneda;
import com.alura.conversor.servicio.ConsultaMoneda;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        List<Conversion> historial = new ArrayList<>();
        int opcion = 0;

        while (opcion != 9) {
            System.out.println("\n***********************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println();
            System.out.println("1) Dólar =>> Peso argentino");
            System.out.println("2) Peso argentino =>> Dólar");
            System.out.println("3) Dólar =>> Real brasileño");
            System.out.println("4) Real brasileño =>> Dólar");
            System.out.println("5) Dólar =>> Peso colombiano");
            System.out.println("6) Peso colombiano =>> Dólar");
            System.out.println("7) Dólar =>> Peso chileno");
            System.out.println("8) Peso chileno =>> Dólar");
            System.out.println("9) Ver historial de conversiones");
            System.out.println("10) Salir");
            System.out.println("Elija una opción válida:");
            System.out.println("***********************************************");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor ingrese un número.");
                continue;
            }

            if (opcion == 10) {
                System.out.println("Gracias por usar el Conversor de Moneda. ¡Hasta luego!");
                break;
            }

            if (opcion == 9) {
                mostrarHistorial(historial);
                opcion = 0;
                continue;
            }

            if (opcion < 1 || opcion > 10) {
                System.out.println("Opción no válida. Intente de nuevo.");
                continue;
            }

            System.out.println("Ingrese el valor que desea convertir:");
            double valor;
            try {
                valor = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido. Por favor ingrese un número.");
                continue;
            }

            String monedaBase;
            String monedaDestino;

            switch (opcion) {
                case 1 -> { monedaBase = "USD"; monedaDestino = "ARS"; }
                case 2 -> { monedaBase = "ARS"; monedaDestino = "USD"; }
                case 3 -> { monedaBase = "USD"; monedaDestino = "BRL"; }
                case 4 -> { monedaBase = "BRL"; monedaDestino = "USD"; }
                case 5 -> { monedaBase = "USD"; monedaDestino = "COP"; }
                case 6 -> { monedaBase = "COP"; monedaDestino = "USD"; }
                case 7 -> { monedaBase = "USD"; monedaDestino = "CLP"; }
                case 8 -> { monedaBase = "CLP"; monedaDestino = "USD"; }
                default -> { continue; }
            }

            try {
                Moneda resultado = consulta.convertir(monedaBase, monedaDestino, valor);
                System.out.printf("El valor %.2f [%s] corresponde al valor final de =>> %.2f [%s]%n",
                        valor, monedaBase, resultado.conversion_result(), monedaDestino);

                Conversion registro = new Conversion(
                        monedaBase, monedaDestino, valor,
                        resultado.conversion_result(), resultado.conversion_rate(),
                        LocalDateTime.now()
                );
                historial.add(registro);
            } catch (RuntimeException e) {
                System.out.println("No fue posible realizar la conversión: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void mostrarHistorial(List<Conversion> historial) {
        if (historial.isEmpty()) {
            System.out.println("\nNo hay conversiones registradas aún.");
            return;
        }
        System.out.println("\n=============== Historial de Conversiones ===============");
        for (int i = 0; i < historial.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, historial.get(i));
        }
        System.out.println("=========================================================");
        System.out.printf("Total de conversiones realizadas: %d%n", historial.size());
    }
}

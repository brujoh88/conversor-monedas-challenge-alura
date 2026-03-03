package com.alura.conversor.servicio;

import com.alura.conversor.modelo.Moneda;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {

    private static final String API_KEY = "832da9ec36a5fc203364e2d7";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public Moneda convertir(String monedaBase, String monedaDestino, double cantidad) {
        URI direccion = URI.create(BASE_URL + API_KEY + "/pair/" + monedaBase + "/" + monedaDestino + "/" + cantidad);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Moneda.class);
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar la API: " + e.getMessage());
        }
    }
}

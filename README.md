# Conversor de Monedas

Challenge del programa Oracle Next Education (ONE) - Alura LATAM.

Aplicación de consola en Java que convierte entre distintas monedas utilizando tasas de cambio en tiempo real.

## Conversiones disponibles

- Dólar (USD) <-> Peso argentino (ARS)
- Dólar (USD) <-> Real brasileño (BRL)
- Dólar (USD) <-> Peso colombiano (COP)
- Dólar (USD) <-> Peso chileno (CLP)

## Funcionalidades

- Conversión de monedas en tiempo real usando la API de [ExchangeRate](https://www.exchangerate-api.com/)
- Historial de conversiones realizadas durante la sesión
- Registros con marca de tiempo (fecha y hora de cada conversión)

## Tecnologías

- Java 17
- Maven
- Gson (Google)
- HttpClient (java.net.http)

## Cómo ejecutar

1. Clonar el repositorio
2. Abrir el proyecto en IntelliJ IDEA
3. Esperar a que Maven descargue las dependencias
4. Ejecutar la clase `Principal.java`

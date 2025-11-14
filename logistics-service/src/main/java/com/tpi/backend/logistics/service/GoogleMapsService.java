package com.tpi.backend.logistics.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class GoogleMapsService {

    private final WebClient.Builder webClientBuilder;

    @Value("${google.maps.api-key}")
    private String apiKey;

    @Value("${google.maps.distance-matrix-url}")
    private String distanceMatrixUrl;

    public DistanciaResultado calcularDistancia(Double origenLat, Double origenLng, 
                                                 Double destinoLat, Double destinoLng) {
        log.info("Calculando distancia entre ({},{}) y ({},{})", 
                 origenLat, origenLng, destinoLat, destinoLng);

        try {
            String origen = origenLat + "," + origenLng;
            String destino = destinoLat + "," + destinoLng;

            Map<String, Object> response = webClientBuilder.build()
                .get()
                .uri(uriBuilder -> uriBuilder
                    .scheme("https")
                    .host("maps.googleapis.com")
                    .path("/maps/api/distancematrix/json")
                    .queryParam("origins", origen)
                    .queryParam("destinations", destino)
                    .queryParam("key", apiKey)
                    .build())
                .retrieve()
                .bodyToMono(Map.class)
                .block();

            if (response != null && "OK".equals(response.get("status"))) {
                Map<String, Object> row = ((Map<String, Object>[]) response.get("rows"))[0];
                Map<String, Object> element = ((Map<String, Object>[]) row.get("elements"))[0];

                if ("OK".equals(element.get("status"))) {
                    Map<String, Object> distance = (Map<String, Object>) element.get("distance");
                    Map<String, Object> duration = (Map<String, Object>) element.get("duration");

                    double distanciaMetros = ((Number) distance.get("value")).doubleValue();
                    double duracionSegundos = ((Number) duration.get("value")).doubleValue();

                    double distanciaKm = distanciaMetros / 1000.0;
                    double duracionHoras = duracionSegundos / 3600.0;

                    log.info("Distancia calculada: {} km, Duración: {} horas", distanciaKm, duracionHoras);

                    return new DistanciaResultado(distanciaKm, duracionHoras);
                }
            }

            log.warn("No se pudo calcular la distancia con Google Maps API");
            // Fallback: calcular distancia euclidiana aproximada
            return calcularDistanciaEuclidiana(origenLat, origenLng, destinoLat, destinoLng);

        } catch (Exception e) {
            log.error("Error al consultar Google Maps API: {}", e.getMessage());
            // Fallback: calcular distancia euclidiana aproximada
            return calcularDistanciaEuclidiana(origenLat, origenLng, destinoLat, destinoLng);
        }
    }

    private DistanciaResultado calcularDistanciaEuclidiana(Double lat1, Double lng1, 
                                                            Double lat2, Double lng2) {
        // Fórmula de Haversine para distancia entre dos puntos en la Tierra
        final int RADIO_TIERRA_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lng2 - lng1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distanciaKm = RADIO_TIERRA_KM * c;

        // Estimar duración asumiendo velocidad promedio de 60 km/h
        double duracionHoras = distanciaKm / 60.0;

        log.info("Distancia calculada (fallback): {} km, Duración estimada: {} horas", 
                 distanciaKm, duracionHoras);

        return new DistanciaResultado(distanciaKm, duracionHoras);
    }

    public static class DistanciaResultado {
        private final Double distanciaKm;
        private final Double duracionHoras;

        public DistanciaResultado(Double distanciaKm, Double duracionHoras) {
            this.distanciaKm = distanciaKm;
            this.duracionHoras = duracionHoras;
        }

        public Double getDistanciaKm() {
            return distanciaKm;
        }

        public Double getDuracionHoras() {
            return duracionHoras;
        }
    }
}

package com.fitness.gateway.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final WebClient userServiceWebClient;

    public Mono<Boolean> validateUser(String keycloakId) {
        return userServiceWebClient.get()
                .uri("/api/users/{keycloakId}/validate", keycloakId)
                .retrieve()
                .bodyToMono(Boolean.class)
                .onErrorResume(e -> {
                    if (e instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) e;

                        if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                            log.info("Usuario con keycloakId '{}' no encontrado en el backend. Se considera válido para nuevo registro.", keycloakId);
                            return Mono.just(false);
                        }
                        else if (ex.getStatusCode().is4xxClientError()) {
                            log.warn("Error de cliente al validar usuario {}: Status {}, Body {}", keycloakId, ex.getStatusCode(), ex.getResponseBodyAsString());
                            return Mono.error(new IllegalArgumentException("Solicitud de validación inválida."));
                        }
                        else if (ex.getStatusCode().is5xxServerError()) {
                            log.error("Error del servidor al validar usuario {}: Status {}", keycloakId, ex.getStatusCode());
                            return Mono.error(new RuntimeException("El servicio de usuarios no está disponible."));
                        }
                    }
                    log.error("Error inesperado al validar usuario {}: {}", keycloakId, e.getMessage());
                    return Mono.error(e);
                });
    }

    public Mono<UserResponse> registerUser(RegisterRequest request) {
        return userServiceWebClient.post()
                .uri("/api/users/register")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(UserResponse.class)
                .onErrorResume(e -> {
                    if (e instanceof WebClientResponseException) {
                        WebClientResponseException ex = (WebClientResponseException) e;

                        if (ex.getStatusCode() == HttpStatus.CONFLICT) {
                            log.warn("Intento de registrar un usuario que ya existe: {}", request.getEmail());
                            return Mono.error(new IllegalStateException("El usuario ya existe."));
                        }
                        else if (ex.getStatusCode() == HttpStatus.BAD_REQUEST) {
                            log.error("Datos de registro inválidos para {}: {}", request.getEmail(), ex.getResponseBodyAsString());
                            return Mono.error(new IllegalArgumentException("Datos de registro inválidos."));
                        }
                        else if (ex.getStatusCode().is5xxServerError()) {
                            log.error("Error del servidor al registrar usuario {}: Status {}", request.getEmail(), ex.getStatusCode());
                            return Mono.error(new RuntimeException("El servicio de usuarios no pudo procesar el registro."));
                        }
                    }
                    log.error("Error inesperado al registrar usuario {}: {}", request.getEmail(), e.getMessage());
                    return Mono.error(e);
                });
    }
}

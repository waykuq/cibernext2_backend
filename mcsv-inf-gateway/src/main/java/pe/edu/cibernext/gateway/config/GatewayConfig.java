package pe.edu.cibernext.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Ruta para autenticación
                .route("mcsv-auth-login", r -> r
                        .path("/api/auth/**")
                        .uri("lb://mcsv-auth"))

                // Ruta para gestión de usuarios
                .route("mcsv-auth-users", r -> r
                        .path("/api/users/**")
                        .uri("lb://mcsv-auth"))

                // Ruta para gestión de usuarios
                .route("mcsv-auth-usuarios", r -> r
                        .path("/api/usuarios/**")
                        .uri("lb://mcsv-auth"))


                // ============= Documentación OpenAPI =============


                 // Proxy completo del micro auth (incluye Swagger UI y api-docs)
                .route("mcsv-auth-all", r -> r
                        .path("/mcsv-auth/**")
                        .filters(f -> f.stripPrefix(1)) // quita "/mcsv-auth"
                        .uri("lb://mcsv-auth"))

                .route("mcsv-catalogo-academico-all", r -> r
                        .path("/mcsv-catalogo-academico/**")
                        .filters(f -> f.stripPrefix(1)) // quita "/mcsv-auth"
                        .uri("lb://mcsv-catalogo-academico"))

               /* .route("mcsv-auth-all", r -> r
                        .path("/mcsv-auth/**")
                        .filters(f -> f
                                .rewritePath("/mcsv-auth(?<segment>.*)", "${segment}")
                                .removeRequestHeader("Cookie"))
                        .uri("lb://mcsv-auth"))*/

                // Ruta temporal para el monolito (baja prioridad)
                .route("monolito", r -> r
                        .path("/api/**")

                        .uri("http://localhost:8081"))

                .build();
    }
}
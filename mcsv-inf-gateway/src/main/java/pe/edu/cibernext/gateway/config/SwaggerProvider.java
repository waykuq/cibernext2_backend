package pe.edu.cibernext.gateway.config;

import org.springdoc.core.properties.AbstractSwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@Primary
public class SwaggerProvider extends AbstractSwaggerUiConfigProperties.SwaggerUrl {

    private final RouteDefinitionLocator locator;
    private final SwaggerUiConfigProperties swaggerUiConfigProperties;

    public SwaggerProvider(RouteDefinitionLocator locator, SwaggerUiConfigProperties swaggerUiConfigProperties) {
        this.locator = locator;
        this.swaggerUiConfigProperties = swaggerUiConfigProperties;
    }

    public Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> getUrls() {
        Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> urls = new HashSet<>();
        List<RouteDefinition> definitions = locator.getRouteDefinitions().collectList().block();

        if (definitions != null) {
            definitions.forEach(routeDefinition -> {
                String name = routeDefinition.getId();
                if (name.contains("mcsv-")) {
                    String serviceName = name.replace("-api", "");
                    AbstractSwaggerUiConfigProperties.SwaggerUrl swaggerUrl =
                            new AbstractSwaggerUiConfigProperties.SwaggerUrl();
                    swaggerUrl.setName(serviceName);
                    swaggerUrl.setUrl("/" + serviceName + "/v3/api-docs");
                    urls.add(swaggerUrl);
                }
            });
        }

        return urls;
    }

    /*
    public Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> getUrls() {
        Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> urls = new HashSet<>();
        List<RouteDefinition> definitions = locator.getRouteDefinitions().collectList().block();

        if (definitions != null) {
            definitions.forEach(routeDefinition -> {
                String id = routeDefinition.getId();
                // Solo tomar las rutas que exponen los api-docs
                if (id.endsWith("-api-docs")) {
                    String serviceName = id.replace("-api-docs", ""); // ej: mcsv-auth-api-docs -> mcsv-auth
                    AbstractSwaggerUiConfigProperties.SwaggerUrl swaggerUrl =
                            new AbstractSwaggerUiConfigProperties.SwaggerUrl();
                    swaggerUrl.setName(serviceName);
                    swaggerUrl.setUrl("/" + serviceName + "/v3/api-docs");
                    urls.add(swaggerUrl);
                }
            });
        }

        return urls;
    }*/
}

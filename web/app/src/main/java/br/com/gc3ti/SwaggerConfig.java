package br.com.gc3ti;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Configuration
public class SwaggerConfig {

    @Value("${springdoc.version}")
    private String apiVersion;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("GC3 Libraries API")
                        .version(apiVersion)
                        .description("Documentação da API principal"));
    }

    @Bean
    public List<GroupedOpenApi> apis(ApplicationContext applicationContext) {
        List<GroupedOpenApi> groups = new ArrayList<>();

        // pega todos os beans anotados com @RestController
        Map<String, Object> controllers = applicationContext.getBeansWithAnnotation(RestController.class);

        // regex para achar pacotes com v1, v2, v3...
        Pattern versionPattern = Pattern.compile("\\.(v\\d+)\\.");

        Set<String> versions = new HashSet<>();

        for (Object controller : controllers.values()) {
            String pkg = controller.getClass().getPackageName();
            Matcher matcher = versionPattern.matcher(pkg);
            if (matcher.find()) {
                String version = matcher.group(1);
                versions.add(version);
            }
        }

        if (!versions.isEmpty()) {
            for (String version : versions) {
                groups.add(GroupedOpenApi.builder()
                        .group("API " + version.toUpperCase())
                        .pathsToMatch("/" + version + "/**")
                        .build());
            }
        }
        // fallback: apenas um grupo geral - sempre será colocado
        groups.add(GroupedOpenApi.builder()
                .group("API vAll")
                .pathsToMatch("/v*/**")
                .build());

        return groups;
    }
}

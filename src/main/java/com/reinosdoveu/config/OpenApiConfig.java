package com.reinosdoveu.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarOpenApi() {
        String nomeSeguranca = "basicAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Reinos do Véu API")
                        .version("0.2.0")
                        .description("""
                                API backend do jogo medieval Reinos do Véu.

                                Fluxo recomendado para testar:
                                1. Autorize no Swagger com admin/admin123.
                                2. Acesse GET /api/guia/fluxo-inicial.
                                3. Crie um herói.
                                4. Consulte o status da campanha.
                                5. Liste missões disponíveis.
                                6. Inicie combate por missão.
                                7. Use habilidades no combate.

                                O Swagger é apenas a bancada de teste do backend.
                                Futuramente o jogo terá tela de login, criação de herói,
                                mapa, missões, combate visual, inventário e loja.
                                """))
                .components(new Components()
                        .addSecuritySchemes(nomeSeguranca,
                                new SecurityScheme()
                                        .name(nomeSeguranca)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList(nomeSeguranca));
    }
}
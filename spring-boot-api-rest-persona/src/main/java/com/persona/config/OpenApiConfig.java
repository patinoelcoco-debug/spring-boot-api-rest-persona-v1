package com.persona.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;

@Configuration
@OpenAPIDefinition(info = @Info( 
		title = "API V1 DE PERSONAS, CRUD.",
		version = "1.0",
		description = "Documentacion de API REST para gestion de Personas."
		+ "Incluye ENDPOINTS/RECURSOS PARA AGREGAR, CONSULTAR, ELIMINAR, MOIFICAR",
		contact = @Contact(
				name = "Soporte Tecnico - Empresa XXXXX",
				email = "soporte@nombreempresa.com",
				url = "https://empresa.com"
				),
		license = @License(
				name = "Licencia Propietaria de Nombre Empresa",
				url = "https://empresa.com/licencia"
				)
		),
servers = {
		@Server(url = "https://localhost:7575",
				description = "Operaciones locacales de Personas"),
		@Server(url = "https://api.empresa.com",
		description = "Operaciones en produccion de Personas")
		
},
tags = {
		@Tag(name = "Personas",
				description = "Operaciones de gestion de personas")
		
},
security = {
		@SecurityRequirement(name = "bearerAuth")
}
)
@SecurityScheme(
		name = "bearerAuth",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer",
		bearerFormat = "JWT"
		)

public class OpenApiConfig {

}

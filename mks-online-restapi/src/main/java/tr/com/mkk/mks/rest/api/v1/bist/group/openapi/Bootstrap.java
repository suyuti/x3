package tr.com.mkk.mks.rest.api.v1.bist.group.openapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;



@SecurityScheme(
		  name = "BearerJWT",
		  type = SecuritySchemeType.HTTP,
		  bearerFormat = "JWT",
		  scheme = "bearer"
		)
@OpenAPIDefinition(
	    info = @Info(
	        title = "MKS OE BIST GROUP SERVİSLERİ", 
	        version = "1.0", 
	        description = "[Borsa İstanbul ve TakasBank Servisleri REST API Teknik Kılavuz]",
	        contact = @Contact(name="İletişim Formu",url = "https://www.mkk.com.tr/iletisim-formu")
	    ),
	    security=@SecurityRequirement(
				  name = "BearerJWT"
	    ),
	    servers = {
	    		@Server(url = "https://dpmtbtest.mkk.com.tr", description = "Bist test network"),
	    }
	)


public class Bootstrap {}


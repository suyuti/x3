package tr.com.mkk.mks.rest.api.v1.async.other.openapi;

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
	        title = "MKS OE OpenApi Asenkron Diğer İşlemler Sonucu Sorgulama Servisleri", 
	        version = "1.0", 
	        description = "[MKS Online Entegrasyon REST API Teknik Kılavuz](https://www.mkk.com.tr/saklama-hizmetleri/bilgi-merkezi/formatlar)",
	        termsOfService = "https://www.mkk.com.tr/gizlilik-politikasi",
	        contact = @Contact(name="İletişim Formu",url = "https://www.mkk.com.tr/iletisim-formu")
	    ),
	    security=@SecurityRequirement(
				  name = "BearerJWT"
	    ),
	    servers = {
	    		@Server(url = "https://apitest.mkk.com.tr/v1", description = "Bist test network"),
	    		@Server(url = "https://apitestint.mkk.com.tr/v1", description = "Internet test network")
	    }
	)
	public class Bootstrap {	}


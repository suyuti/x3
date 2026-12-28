package tr.com.mkk.mks.rest.api.v1.tool.service;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.RSAKey;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.test.model.JwsService;

@Path("tool")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class JwsApi {

	@POST
	@Path("/jws")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "JwsService", description = "", tags = { "Json message Signer" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = JwsService.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response jwsService(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) JwsService message) {
		Response response = null;
		JwsService returnMessage = new JwsService();
		try {

			String privateKeyPEM = message.getKey()
			        .replace("-----BEGIN PRIVATE KEY-----", "")
			        .replace("-----END PRIVATE KEY-----", "")
			        .replaceAll(System.lineSeparator(), "")
			        .replace(" ", "");

			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(Base64Util.decodeWithMimeDecoder(privateKeyPEM));
			PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
			RSAPrivateKey javaRSAPrivateKey = (RSAPrivateKey) privateKey;
			RSAPrivateCrtKey javaRSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
			RSAPublicKeySpec publicKeySpec = new RSAPublicKeySpec(javaRSAPrivateCrtKey.getModulus(), javaRSAPrivateCrtKey.getPublicExponent());
			RSAPublicKey javaRSAPublicKey = (RSAPublicKey) keyFactory.generatePublic(publicKeySpec);

			RSAKey rsaJWK = new RSAKey.Builder(javaRSAPublicKey)
			        .privateKey(javaRSAPrivateKey)
			        .build();

			//RSAKey rsaPublicJWK = rsaJWK.toPublicJWK();

			// Create RSA-signer with the private key
			JWSSigner signer = new RSASSASigner(rsaJWK);

			// Prepare JWS object with simple string as payload
			JWSObject jwsObject = new JWSObject(
			        new JWSHeader.Builder(new JWSAlgorithm("RS256")).keyID(rsaJWK.getKeyID()).build(),
			        new Payload(message.getMsg()));

			// Compute the RSA signature
			jwsObject.sign(signer);

			returnMessage.setMsg(jwsObject.serialize());
			returnMessage.setKey("");

			response = Response.ok().entity(returnMessage).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			returnMessage.setMsg(e.getMessage());
			returnMessage.setMsg("");
			response = Response.serverError().entity(returnMessage).build();
		}

		return response;

	}
}

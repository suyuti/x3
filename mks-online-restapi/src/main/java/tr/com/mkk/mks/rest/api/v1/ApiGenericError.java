package tr.com.mkk.mks.rest.api.v1;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;

@Provider
public class ApiGenericError implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {
        return Response.status(Response.Status.BAD_REQUEST)
            .entity(prepareMessage(exception))
            .type(MediaType.APPLICATION_JSON)
            .build();
    }

    private GenericError prepareMessage(Exception exception) {
    	MkkLogger.log(MkkLevel.WARN, "ApiGenericError >> Exception: " + Tools.stackTraceToString(exception));
        GenericError error = new GenericError();  
        error.setMessage(exception.getMessage());
        error.setCause(String.valueOf(exception.getCause()));
    	MkkLogger.log(MkkLevel.WARN, "ApiGenericError >> API error: " + error.toString());
        return error;
    }
}

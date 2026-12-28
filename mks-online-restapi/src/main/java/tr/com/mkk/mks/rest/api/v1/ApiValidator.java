package tr.com.mkk.mks.rest.api.v1;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;

@Provider
public class ApiValidator implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        return Response.status(Response.Status.BAD_REQUEST)
            .entity(prepareMessage(exception))
            .type(MediaType.APPLICATION_JSON)
            .build();
    }

    private GenericError prepareMessage(ConstraintViolationException exception) {
        List<String> validationErrorList  = new ArrayList<>();
        for (ConstraintViolation<?> cv : exception.getConstraintViolations()) {
        	validationErrorList.add(cv.getPropertyPath() + ":" + cv.getMessage() );
        }
        
        GenericError error = new GenericError();  
        error.setValidationError(validationErrorList);
    	MkkLogger.log(MkkLevel.WARN, "ApiValidator >> API ConstraintViolationException: " + error.toString());
        return error;
    }
}

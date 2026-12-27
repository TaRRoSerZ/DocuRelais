package be.docurelais.recipient;

import ch.qos.logback.core.joran.util.ParentTag_Tag_Class_Tuple;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RecipientExceptionHandler {
    @ExceptionHandler(InvalidDestinationException.class)
    public ProblemDetail handleInvalidDestination(InvalidDestinationException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

}

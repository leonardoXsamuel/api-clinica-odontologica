package odontologica.clinica.clinicaOdont.exceptions.advice;


import jakarta.servlet.http.HttpServletRequest;
import odontologica.clinica.clinicaOdont.exceptions.ResourceNotFoundException;
import odontologica.clinica.clinicaOdont.exceptions.agendamento.AgendamentoAlreadsExistsException;
import odontologica.clinica.clinicaOdont.exceptions.dentista.DentistaAlreadsExistsException;
import odontologica.clinica.clinicaOdont.exceptions.dentista.InvalidCroException;
import odontologica.clinica.clinicaOdont.exceptions.paciente.PacienteAlreadsExistsException;
import odontologica.clinica.clinicaOdont.exceptions.servico.ServicoAlreadsExistsException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorJson> buildResponseEntity(String message, HttpStatus status, HttpServletRequest request) {
        ErrorJson errorJson = new ErrorJson(
                message,
                status.getReasonPhrase(),
                status.value(),
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(errorJson);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorJson> handleDataIntegrity(DataIntegrityViolationException exception, HttpServletRequest request) {
        return buildResponseEntity("Erro de Integridade de Dados. Registro já existe ou viola regra de integridade.",
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(InvalidCroException.class)
    public ResponseEntity<ErrorJson> HandlerInvalidCroException(InvalidCroException exception, HttpServletRequest request) {
        return buildResponseEntity(exception.getMessage(),
                HttpStatus.BAD_REQUEST,
                request
        );
    }

    @ExceptionHandler({
            DentistaAlreadsExistsException.class,
            PacienteAlreadsExistsException.class,
            ServicoAlreadsExistsException.class,
            AgendamentoAlreadsExistsException.class
    })
    public ResponseEntity<ErrorJson> handleAlreadyExists(RuntimeException ex, HttpServletRequest request) {

        return buildResponseEntity(
                ex.getMessage(),
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorJson> handleGenericException(Exception ex, HttpServletRequest request) {
        return buildResponseEntity("Ocorreu um erro interno inesperado.",
                HttpStatus.INTERNAL_SERVER_ERROR,
                request
        );
    }

    @ExceptionHandler
    public ResponseEntity<ErrorJson> HandlerResourceNotFoundException(ResourceNotFoundException exception, HttpServletRequest request) {
        return buildResponseEntity(
                exception.getMessage(),
                HttpStatus.NOT_FOUND,
                request
        );
    }

}

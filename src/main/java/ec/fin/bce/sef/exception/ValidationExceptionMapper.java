package ec.fin.bce.sef.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ec.fin.bce.sef.dto.RespuestaGeneralDto;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException ex) {

        List<Map<String, Object>> errores = ex.getConstraintViolations().stream().map(v -> {
            Map<String, Object> error = new HashMap<>();
            error.put("campo", v.getPropertyPath() != null ? v.getPropertyPath().toString() : null);
            error.put("mensaje", v.getMessage());
            error.put("valorInvalido", v.getInvalidValue());
            return error;
        }).collect(Collectors.toList());

        RespuestaGeneralDto resDto = new RespuestaGeneralDto();
        resDto.setEsError(Boolean.TRUE);
        resDto.setMensajeError("Errores de Validación de Datos Enviados al REST");
        resDto.setResultado(errores);

        return Response.status(Response.Status.BAD_REQUEST).entity(resDto).build();
    }

}

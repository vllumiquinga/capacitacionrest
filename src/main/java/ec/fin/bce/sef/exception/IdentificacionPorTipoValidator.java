package ec.fin.bce.sef.exception;

import java.util.Set;

import ec.fin.bce.sef.dto.ConsultaFormularioDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IdentificacionPorTipoValidator implements ConstraintValidator<ValidIdentificacionPorTipo, ConsultaFormularioDto> {

    @Override
    public boolean isValid(ConsultaFormularioDto dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }
        
        if (dto.getTipoIdentificacion() == null || dto.getIdentificacion() == null) {
            return true; // otras anotaciones se encargarán
        }

        String tipo = this.validarOtros(dto.getTipoIdentificacion());
        String id = dto.getIdentificacion();
        
        boolean valido = true;

        switch (tipo.toUpperCase()) {
            case "C": // Cédula = 10 dígitos
                valido = id.matches("\\d{10}");
                agregarMensaje(context, "La cédula debe tener exactamente 10 dígitos numéricos");
                break;

            case "U": // RUC = 13 dígitos
                valido = id.matches("\\d{13}");
                agregarMensaje(context, "El RUC debe tener exactamente 13 dígitos numéricos");
                break;

            case "P": // Pasaporte = letras o números sin restricción
                valido = id.matches("[A-Za-z0-9]+");
                agregarMensaje(context, "El pasaporte solo puede contener letras y dígitos.");
                break;

            default:
                valido = false;
                agregarMensaje(context, "El tipo de identificación no es válido.");
                break;
        }

        return valido;
    }

    private String validarOtros(String tipo) {
        if (Set.of("L", "I", "R").contains(tipo.toUpperCase())) {
            return "P";
        } else {
            return tipo;
        }
    }

    private void agregarMensaje(ConstraintValidatorContext context, String mensaje) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(mensaje).addPropertyNode("identificacion").addConstraintViolation();
    }

}

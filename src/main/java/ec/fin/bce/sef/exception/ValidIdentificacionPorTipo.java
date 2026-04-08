package ec.fin.bce.sef.exception;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = IdentificacionPorTipoValidator.class)
@Retention(RUNTIME)
@Target(TYPE)
public @interface ValidIdentificacionPorTipo {

    String message() default "La identificación no corresponde con el tipo especificado.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}

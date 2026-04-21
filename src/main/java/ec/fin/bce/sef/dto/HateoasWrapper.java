package ec.fin.bce.sef.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "HateoasWrapper", description = "Envoltorio para incluir enlaces dinámicos HATEOAS")
public class HateoasWrapper<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Datos de la respuesta")
    private T data;

    @Schema(description = "Enlaces HATEOAS para navegación", example = "{\"self\": \"http://localhost:8080/api...\", \"crear\": \"http://localhost:8080/api...\"}")
    private Map<String, String> _links = new HashMap<>();

    public HateoasWrapper(T data) {
        this.data = data;
    }

    public void addLink(String rel, String href) {
        this._links.put(rel, href);
    }
}

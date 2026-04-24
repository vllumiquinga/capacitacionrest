package ec.fin.bce.sef.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import ec.fin.bce.sef.dto.ContactoDto;
import ec.fin.bce.sef.dto.DireccionDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import static com.mongodb.client.model.Filters.*;
import org.bson.conversions.Bson;

@ApplicationScoped
public class ContactoMongoDao {

	@Inject
	private MongoDatabase database;

	private static final String COLLECTION_NAME = "contactos";

	public void insertar(ContactoDto contacto) {
		MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);
		Document doc = new Document().append("nombres", contacto.getNombres())
				.append("apellido", contacto.getApellido()).append("correo", contacto.getCorreo());

		if (contacto.getDirecciones() != null && !contacto.getDirecciones().isEmpty()) {
			List<Document> direccionesDocs = contacto.getDirecciones().stream()
					.map(d -> new Document().append("numero", d.getNumero()).append("pincipal", d.getPrincipal())
							.append("secundaria", d.getSecundaria()).append("numero", d.getNumero()))
					.collect(Collectors.toList());
			doc.append("direcciones", direccionesDocs);
		}

		collection.insertOne(doc);
	}

	public List<ContactoDto> obtenerTodos() {
		MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);
		List<ContactoDto> contactos = new ArrayList<>();

		for (Document doc : collection.find()) {
			contactos.add(mapDocumentToDto(doc));
		}

		return contactos;
	}

	public List<ContactoDto> buscarPorNombreYApellido(ContactoDto filtro) {
		MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);
		List<ContactoDto> contactos = new ArrayList<>();

		List<Bson> filters = new ArrayList<>();
		if (filtro.getNombres() != null && !filtro.getNombres().isEmpty()) {
			filters.add(eq("nombres", filtro.getNombres()));
		}
		if (filtro.getApellido() != null && !filtro.getApellido().isEmpty()) {
			filters.add(eq("apellido", filtro.getApellido()));
		}

		Bson query = filters.isEmpty() ? new Document() : and(filters);

		for (Document doc : collection.find(query)) {
			contactos.add(mapDocumentToDto(doc));
		}

		return contactos;
	}

	private ContactoDto mapDocumentToDto(Document doc) {
		ContactoDto dto = new ContactoDto();
		dto.setNombres(doc.getString("nombres"));
		dto.setApellido(doc.getString("apellido"));
		dto.setCorreo(doc.getString("correo"));

		List<Document> direccionesDocs = doc.getList("direcciones", Document.class);
		if (direccionesDocs != null) {
			List<DireccionDto> direcciones = direccionesDocs.stream().map(d -> {
				DireccionDto dDto = new DireccionDto();
				dDto.setNumero(d.getString("numero"));
				dDto.setPrincipal(d.getString("principal"));
				dDto.setSecundaria(d.getString("secundaria"));
				dDto.setTipo(d.getString("tipo"));
				return dDto;
			}).collect(Collectors.toList());
			dto.setDirecciones(direcciones);
		}
		return dto;
	}
}

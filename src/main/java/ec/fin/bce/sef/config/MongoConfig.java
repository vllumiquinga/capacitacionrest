package ec.fin.bce.sef.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class MongoConfig {

	@Inject
	@ConfigProperty(name = "mongodb.uri")
	String uri;

	@Inject
	@ConfigProperty(name = "mongodb.database")
	String dbName;

	@Produces
	@ApplicationScoped
	public MongoClient mongoClient() {
		return MongoClients.create(uri);
	}

	@Produces
	@ApplicationScoped
	public MongoDatabase mongoDatabase(MongoClient client) {
		return client.getDatabase(dbName);
	}

}

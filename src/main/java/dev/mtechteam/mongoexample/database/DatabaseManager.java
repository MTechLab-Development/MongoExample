package dev.mtechteam.mongoexample.database;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import dev.mtechteam.mongoexample.utils.EnvUtil;
import org.bson.UuidRepresentation;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.pojo.PojoCodecProvider;


public class DatabaseManager {
    private static final DatabaseManager instance = new DatabaseManager();
    public static DatabaseManager getInstance() {
        return instance;
    }

    private final MongoDatabase database;
    public MongoDatabase getDatabase() {
        return database;
    }

    private DatabaseManager() {
        String connectionString = EnvUtil.get("MONGO_CONNECTION_STRING").orElseThrow();
        String databaseName = EnvUtil.get("MONGO_DATABASE").orElseThrow();
        var pojoCodecRegistry = CodecRegistries.fromRegistries(
                MongoClientSettings.getDefaultCodecRegistry(),
                CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build())
        );
        MongoClient client = MongoClients.create(MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(connectionString))
                .uuidRepresentation(UuidRepresentation.STANDARD)
                .build());
        this.database = client.getDatabase(databaseName).withCodecRegistry(pojoCodecRegistry);
    }

}

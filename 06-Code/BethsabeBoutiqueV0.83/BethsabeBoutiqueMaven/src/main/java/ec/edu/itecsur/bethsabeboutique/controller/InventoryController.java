package ec.edu.itecsur.bethsabeboutique.controller;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import ec.edu.itecsur.bethsabeboutique.utils.JsonManager;
import org.bson.Document;

/**
 *
 * @author Raymy
 */
public class InventoryController {
    MongoClient client;
    MongoDatabase database;
    MongoCollection<Document> collection;
    JsonManager jsonManager = new JsonManager();

    public InventoryController(MongoClient client) {
        this.client = client;
        this.database = client.getDatabase("BethsabeBoutique");
        this.collection = database.getCollection("Dresses");
    }
    
    
    
    public void addDressToDb(String dressData) {
        Document dressDoc = Document.parse(dressData);
        collection.insertOne(dressDoc);
    }
    
    public void deleteDressOfDb(String dressId) {
        Document filter = new Document("id", dressId);
        collection.deleteOne(filter);
    }
    
    public FindIterable<Document> retrieveDocuments() {
        Document filter = new Document(); // Filtro vacío para obtener todos los documentos
        FindIterable<Document> documents = collection.find(filter);
        return documents;
    }
}

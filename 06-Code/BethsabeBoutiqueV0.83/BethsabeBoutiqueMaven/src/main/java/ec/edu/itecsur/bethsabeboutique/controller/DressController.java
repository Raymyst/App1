package ec.edu.itecsur.bethsabeboutique.controller;

import com.mongodb.client.FindIterable;
import ec.edu.itecsur.bethsabeboutique.model.FormData;
import ec.edu.itecsur.bethsabeboutique.model.Dress;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import ec.edu.itecsur.bethsabeboutique.utils.JsonManager;
import org.bson.Document;

/**
 *
 * @author Raymy
 */
public class DressController {
    JsonManager jsonManager = new JsonManager();
    MongoClient client;
    InventoryController inventoryController;

    public DressController(MongoClient client) {
        this.client = client;
        inventoryController = new InventoryController(client);
    }
    
    public void addDress(FormData formData) {
        int id = calculateId();
        float price = Float.parseFloat(formData.getPrice());
        String name = formData.getName();
        String size = formData.getSize();
        LocalDate registerDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String date = registerDate.format(formatter);
        int quantity = Integer.parseInt(formData.getQuantity());
        
        
        Dress dress = new Dress(id, price, name, size, date, quantity);
        String dressData = jsonManager.convertToJson(dress);
        inventoryController.addDressToDb(dressData);
        
    }
    public int calculateId() {
        MongoCollection collection = client.getDatabase("BethsabeBoutique").getCollection("Aux");
        Document filter = new Document(); // Filtro vacío para obtener todos los documentos
        FindIterable<Document> documents = collection.find(filter);
        int lastId = 0;
        for (Document document : documents) {
            lastId = document.getInteger("lastId");
        }

        int id = lastId+1;
        filter = new Document("lastId", lastId);
        Document actualizacion = new Document("$set", new Document("lastId", id));
        collection.updateOne(filter, actualizacion);
        return id;
    }
}

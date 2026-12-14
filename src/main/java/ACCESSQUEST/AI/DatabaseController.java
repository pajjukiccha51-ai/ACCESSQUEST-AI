
package ACCESSQUEST.AI;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseController {

    private final MongoTemplate mongoTemplate;

    @Value("${spring.mongodb.database:NOT_FOUND}")
    private String databaseProperty;

    public DatabaseController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @GetMapping("/db-test")
    public String testDatabase() {

        System.out.println("Database API is executing!");

        Document user = new Document();
        user.append("name", "Prajwal");
        user.append("project", "ACCESSQUEST AI");
        user.append("status", "Database Connected");

        mongoTemplate.insert(user, "connection_test");

        System.out.println("Data inserted successfully!");

        return "MongoDB Connected Successfully!";
    }

    @GetMapping("/db-name")
    public String getDatabaseName() {
        return mongoTemplate.getDb().getName();
    }

    @GetMapping("/db-info")
    public String getDbInfo() {

        return "Database property: " + databaseProperty
                + " | Connected database: "
                + mongoTemplate.getDb().getName();
    }
}

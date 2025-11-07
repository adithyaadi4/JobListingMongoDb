package com.adithya.joblisting.Repo;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import model.Post;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class SearchClass implements SearchRepo {
@Autowired
MongoClient client;
@Autowired
    MongoConverter converter;
    @Override
    public List<Post> findByText(String text) {
        List<Post> posts=new ArrayList<>();
        MongoDatabase database = client.getDatabase("adithya");
        MongoCollection<Document> collection = database.getCollection("JobPost");
        AggregateIterable<Document> result = collection.aggregate(Arrays.asList(new Document("$search",
                new Document("index", "default")
                        .append("text",
                                new Document("query", text)
                                        .append("path", "desc")
                                        .append("matchCriteria", "any")))));

         result.forEach(doc->posts.add(converter.read(Post.class,doc)));
        return posts;
    }
}

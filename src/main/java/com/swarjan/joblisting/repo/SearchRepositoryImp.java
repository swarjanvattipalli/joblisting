package com.swarjan.joblisting.repo;

import com.mongodb.client.*;
import com.swarjan.joblisting.model.Post;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class SearchRepositoryImp implements SearchRepository{

//    MongoClient mongoClient = MongoClients.create(
//            "mongodb://ac-er0us4s-shard-00-00.qq0rlzo.mongodb.net,ac-er0us4s-shard-00-01.qq0rlzo.mongodb.net,ac-er0us4s-shard-00-02.qq0rlzo.mongodb.net/?tls=true&authMechanism=MONGODB-X509&authSource=%24external&maxIdleTimeMS=45000&minPoolSize=0&replicaSet=atlas-8hfpu8-shard-0&compressors=zlib&appName=Data+Explorer--6b1fc14d6ae09ab8640f5930"
//

    @Autowired
    MongoTemplate mongoTemplate;


    @Autowired
    private MongoConverter converter;


    @Override
    public List<Post> searchByText(String text) {
        MongoDatabase database = mongoTemplate.getDb();
        MongoCollection<Document> collection = database.getCollection("Post");
        List<Post> response = new ArrayList<>();

        AggregateIterable<Document> result = collection.aggregate(Arrays.asList(new Document("$search",
                        new Document("text",
                                new Document("query", text)
                                        .append("path", "techs"))),
                new Document("$sort",
                        new Document("exp", -1L)),
                new Document("$limit", 5L)));

        result.forEach(post -> response.add(converter.read(Post.class, post)));
        return response;
    }
}



//package com.swarjan.joblisting.repo;
//
//import com.swarjan.joblisting.model.Post;
//import org.bson.Document;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.mongodb.core.MongoTemplate;
//import org.springframework.data.mongodb.core.convert.MongoConverter;
//import org.springframework.stereotype.Component;
//
//import com.mongodb.client.MongoCollection;
//import com.mongodb.client.AggregateIterable;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//@Component
//public class SearchRepositoryImp implements SearchRepository {
//
//    @Autowired
//    private MongoTemplate mongoTemplate;
//
//    @Autowired
//    private MongoConverter converter;
//
//    @Override
//    public List<Post> searchByText(String text) {
//
//        List<Post> response = new ArrayList<>();
//
//        MongoCollection<Document> collection =
//                mongoTemplate.getCollection("Post");
//
//        AggregateIterable<Document> result =
//                collection.aggregate(Arrays.asList(
//
//                        new Document("$search",
//                                new Document("text",
//                                        new Document("query", text)
//                                                .append("path", "techs")
//                                )
//                        ),
//
//                        new Document("$sort",
//                                new Document("exp", -1)
//                        ),
//
//                        new Document("$limit", 5)
//                ));
//
//        result.forEach(document ->
//                response.add(converter.read(Post.class, document))
//        );
//
//        return response;
//    }
//}

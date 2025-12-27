package matalvesdev.short_url.repository;

import matalvesdev.short_url.entities.UrlEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@EnableMongoRepositories
public interface UrlRepository extends MongoRepository<UrlEntity, String> {
}

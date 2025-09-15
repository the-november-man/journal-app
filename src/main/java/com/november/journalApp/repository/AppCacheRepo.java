package com.november.journalApp.repository;

import com.november.journalApp.entity.AppCacheEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppCacheRepo extends MongoRepository<AppCacheEntity, ObjectId> {

}

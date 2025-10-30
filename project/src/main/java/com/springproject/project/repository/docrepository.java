package com.springproject.project.repository;

import com.springproject.project.schema.docschema;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface docrepository extends MongoRepository<docschema, ObjectId> {

    docschema findByid(ObjectId id);

    void deleteByuserid(ObjectId userid);

    List<docschema> findByuserid(ObjectId id);

    boolean deleteByid(ObjectId id);

}

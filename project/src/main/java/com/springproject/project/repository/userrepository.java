package com.springproject.project.repository;


import com.springproject.project.schema.userschema;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface userrepository extends MongoRepository<userschema, ObjectId> {

    Optional<userschema> findByusername(String username);

    Optional<userschema> findByemail(String email);

    void deleteByid(ObjectId id);

    Optional<userschema> deleteByusername(String username);

    Optional<userschema>findbyresettoken(String resettoken);



}

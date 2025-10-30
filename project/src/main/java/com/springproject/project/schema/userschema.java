package com.springproject.project.schema;

import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.index.IndexOptions;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@NoArgsConstructor
public class userschema {

    private ObjectId id;
    private String username;
    private String email;
    private String password;
    private String resettoken;
    private LocalDateTime tokenexpiry;


    public ObjectId getId() {
        return id;
    }
    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getResettoken() {
        return resettoken;
    }

    public void setResettoken(String resettoken) {
        this.resettoken = resettoken;
    }

    public LocalDateTime getTokenexpiry() {
        return tokenexpiry;
    }

    public void setTokenexpiry(LocalDateTime tokenexpiry) {
        this.tokenexpiry = tokenexpiry;
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

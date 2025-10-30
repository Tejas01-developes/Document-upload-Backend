package com.springproject.project.controller;
import com.springproject.project.email.sendemails;
import com.springproject.project.schema.docschema;
import com.springproject.project.services.docservice;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;



@RestController
@RequestMapping("/start")
public class doccontroller {
    @Autowired
    private sendemails sendemails;

    @Autowired
    private docservice docservice;

   @PostMapping("/upload")
    public ResponseEntity<?> uploadfile(@RequestParam("file") MultipartFile file,Authentication authentication) {
       try {

           String username = authentication.getName();
           docschema savedoc = docservice.uploadfile(file, username);
           return ResponseEntity.status(HttpStatus.CREATED).body(savedoc);
       } catch (IOException e) {
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error uploading file" + e.getMessage());
       }
   }

       @GetMapping("/view")
               public ResponseEntity<List<docschema>>getuserfiles(Authentication authentication){
           String username=authentication.getName();
           List<docschema> files=docservice.getuserfiles(username);
   return ResponseEntity.status(HttpStatus.OK).body(files);
   }

   @GetMapping("/{id}")
    public ResponseEntity<?>getfilebyid(@PathVariable ObjectId id,Authentication authentication){

       String username=authentication.getName();
       docschema files=docservice.getfilebyid(id,username);
       if(files!= null){
           return ResponseEntity.status(HttpStatus.OK).body(files);
       }
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body("file not found or not authorized");
   }

   @PutMapping("/{id}")
    public ResponseEntity<?> updatefile(@PathVariable ObjectId id,@RequestParam("file") MultipartFile newfile,Authentication authentication) {
       try {
           String username = authentication.getName();
           boolean update = docservice.updatefiles(id, newfile, username);
           if (update) {

               return ResponseEntity.status(HttpStatus.OK).body("file updated succesfully ");

           } else {

               return ResponseEntity.status(HttpStatus.NOT_FOUND).body("file not found or unauthorized");
           }
       } catch (IOException e) {

           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error updating file" + e.getMessage());
       }
   }


  @DeleteMapping("/{id}")
  public ResponseEntity<?>deletefile(@PathVariable ObjectId id,Authentication authentication){
       String username= authentication.getName();
       boolean delete=docservice.deletefile(id,username);
       if(delete){
           return ResponseEntity.status(HttpStatus.OK).body("file deleted successfully");
       }else {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("file not found or unauthorized");
       }
  }















}

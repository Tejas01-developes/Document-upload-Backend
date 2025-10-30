package com.springproject.project.services;

import com.springproject.project.repository.docrepository;
import com.springproject.project.repository.userrepository;
import com.springproject.project.schema.docschema;
import com.springproject.project.schema.userschema;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
@Service
public class docservice {
    @Autowired
    private docrepository docrepository;

    @Autowired
    private userrepository userrepository;


    public docschema uploadfile(MultipartFile file,String username)throws IOException {
        Optional<userschema> userdetails= Optional.ofNullable(userrepository.findByusername(username).
                orElseThrow(() -> new RuntimeException("user not found")));



        docschema doc=new docschema();
        doc.setFilename(file.getOriginalFilename());
        doc.getFiledata(file.getBytes());
        doc.getFilesize(file.getSize());
        doc.getFiletype(file.getContentType());

        doc.setUserid( userdetails.get().getId());
        return docrepository.save(doc);
    }

    public List<docschema> getuserfiles(String username){
        userschema userdetail=userrepository.findByusername(username)
                .orElseThrow(()->new RuntimeException("user not found"));

        return docrepository.findByuserid(userdetail.getId());

    }


    public docschema getfilebyid(ObjectId id,String username){
        userschema userdetail=userrepository.findByusername(username)
                .orElseThrow(()->new RuntimeException("user not found"));

        docschema doc=docrepository.findByid(id);
        if(doc!=null && doc.getUserid().equals(userdetail.getId())){
            return doc;
        }
        return null;
    }

    public boolean updatefiles(ObjectId id, MultipartFile newfile, String username) throws IOException{

        userschema userdetail=userrepository.findByusername(username)
                .orElseThrow(()->new RuntimeException("user not found"));



        docschema doc=docrepository.findByid(id);
if (doc==null || !doc.getUserid().equals(userdetail.getId())){
    return false;
}

doc.setFilename(newfile.getOriginalFilename());
doc.setFiledata(newfile.getBytes());
doc.setFilesize(Long.parseLong(newfile.getContentType()));
docrepository.save(doc);
return true;

    }

    public boolean deletefile(ObjectId id,String username){
        userschema userdetail=userrepository.findByusername(username)
                .orElseThrow(()->new RuntimeException("user not found"));

        docschema doc=docrepository.findByid(id);
        if(doc != null && doc.getUserid().equals(userdetail.getId())){

            docrepository.deleteByid(id);
        return true;

        }
        return false;



    }



}

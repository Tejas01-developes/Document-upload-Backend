package com.springproject.project.services;
import com.springproject.project.email.sendemails;
import com.springproject.project.repository.userrepository;
import com.springproject.project.schema.userschema;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class userservice {
    @Autowired
    private userrepository userrepository;

    @Autowired
    private sendemails sendemails;

    @Autowired
    private BCryptPasswordEncoder bcrypt=new BCryptPasswordEncoder();

public void saveuserdetail(userschema usermodel){
    String hash=bcrypt.encode(usermodel.getPassword());
    usermodel.setPassword(hash);
    userrepository.save(usermodel);
}
public Optional<userschema> findbyusername(String username){


     return userrepository.findByusername(username);
}

    public Optional<userschema> findbyemail(String email){


        return userrepository.findByemail(email);
    }





public boolean deletebyid(ObjectId id){
    userrepository.deleteByid(id);
    return true;

}

public  boolean login(String email,String password){
    Optional<userschema> find=userrepository.findByemail(email);

    if(find.isPresent()){
        return  bcrypt.matches(password,find.get().getPassword());


    }

    return false;

}
public boolean delete(String username){
    Optional<userschema> deleteuser=userrepository.deleteByusername(username);
    return true;
}

public String update(String currentusername,String newusername){
    Optional<userschema> find=userrepository.findByusername(currentusername);

    if(find.isEmpty()){

        return "user not found";
    }
    userschema getolddata=find.get();

    if(!currentusername.equals(newusername) && userrepository.findByusername(newusername).isPresent()) {

        return "new username already taken";

    }

    getolddata.setUsername(newusername);

    userrepository.save(getolddata);
    return "update successfully done";

}

public String generetresettoken(String email){
    Optional<userschema> isemail=userrepository.findByemail(email);

    if(isemail.isEmpty()){
        throw new RuntimeException("user with this email not found");

    }
    userschema getdata=isemail.get();

    String token= UUID.randomUUID().toString();
    getdata.setResettoken(token);
    getdata.setTokenexpiry(LocalDateTime.now().plusMinutes(10));



    userrepository.save(getdata);
    return token;
}
public Optional<userschema> validatetoken(String token){
    Optional<userschema> resettoken=userrepository.findbyresettoken(token);

    if(resettoken.isEmpty()){
        throw new RuntimeException("Invalid token");
    }
    userschema gettoken=resettoken.get();
    if(gettoken.getTokenexpiry().isBefore(LocalDateTime.now())){
        throw new RuntimeException("token expired");
    }
    return resettoken;
}

public String resetpassword(String token,String newpassword){
    Optional<userschema> set=validatetoken(token);
    set.get().setPassword(bcrypt.encode(newpassword));
    set.get().setResettoken(null);
    set.get().setTokenexpiry(null);
    set.get().getEmail();
    return set.get().getUsername();



}





}

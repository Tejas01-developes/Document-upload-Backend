package com.springproject.project.controller;

import com.springproject.project.email.sendemails;
import com.springproject.project.schema.userschema;
import com.springproject.project.services.userservice;
import com.springproject.project.token.token;
import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping
public class usercontroller {

    @Autowired
    private userservice userservice;

   @Autowired
   private sendemails sendemails;

   @Autowired
   private BCryptPasswordEncoder bcrypt=new BCryptPasswordEncoder();

   @Autowired
   private token token;


   @PostMapping("/register")
   public ResponseEntity<String> register(@RequestBody userschema postdata, HttpServletResponse resp) {
       Optional<userschema> findemail = userservice.findbyemail(postdata.getEmail());

       if (findemail.isPresent()) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("email is already registered use another");
       }
       userservice.saveuserdetail(postdata);
       try {
           sendemails.sendmails(
                   postdata.getEmail(),
                   "welcome to our website and stay connected with us",
                   "welcome-template"
           );
           return ResponseEntity.status(HttpStatus.OK).body("registration do succesfully");
       }catch (Exception e){
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("usersaved but failed to send email");
       }
   }
   @PostMapping("/login")
public ResponseEntity<String> login(@RequestBody userschema logindata, HttpServletResponse resp, HttpServletRequest req){
       Optional<userschema>findemail=userservice.findbyemail(logindata.getEmail());

       if(findemail.isEmpty()){
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("email not found");
       }
       userschema getlogindata=findemail.get();
      if(!bcrypt.matches(logindata.getPassword(), getlogindata.getPassword())){
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("invalid password");

      }
       String generettoken=token.token(getlogindata.getUsername());
    ResponseCookie cookie=ResponseCookie.from("token",generettoken)
            .httpOnly(true)
            .secure(true)
            .path("/")
            .maxAge(24 * 60 * 60)
            .build();

    resp.setHeader("Set-Cookie", cookie.toString());
    return ResponseEntity.status(HttpStatus.OK).body("login done successfully");
   }

   @PostMapping("/logout")

    public ResponseEntity<String> userlogout(HttpServletRequest req,HttpServletResponse resp){
       ResponseCookie cookie=ResponseCookie.from("token"," ")
               .secure(true)
               .httpOnly(true)
               .maxAge(0)
               .path("/")
               .build();
       resp.setHeader("Set-Cookie", cookie.toString());
       return ResponseEntity.status(HttpStatus.OK).body("logout succesfull");


   }
   @DeleteMapping("/delete")
    public ResponseEntity<String>userdelete(HttpServletResponse resp,HttpServletRequest req){
       String username=(String) req.getAttribute("username");

       if(username==null){
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("username not registered");
       }
       boolean delete=userservice.delete(username);

       if(delete){
           return ResponseEntity.status(HttpStatus.OK).body("delete succesfull");
       }
       return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not deleted some error has occured");



   }

   @PutMapping("/update")
    public ResponseEntity <String> updateuserdata(@RequestBody userschema updatadata,HttpServletRequest req,HttpServletResponse resp){

       String currentusername=(String) req.getAttribute("username");

        userservice.update(currentusername,updatadata.getUsername());
     return    ResponseEntity.status(HttpStatus.OK).body("update succesfull");
   }


   @PostMapping("/forgot")
    public String changepass(@RequestParam String email){
       String token=userservice.generetresettoken(email);

       return "password reset token"+ token;
   }

   @PostMapping("/reset")
    public String resetpass(@RequestParam String token,@RequestParam String newpassword) throws MessagingException {
     String email=  userservice.resetpassword(token,newpassword);

   sendemails.sendmails(
           email,
           "password changed succesfully",
           " Hello, your password was changed successfully. If this wasn't you, please contact support immediately."

   );


       return "password updated successfully";

   }







}

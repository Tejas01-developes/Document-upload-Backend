package com.springproject.project.email;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class sendemails {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;


    public sendemails(JavaMailSender mailSender, TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendmails(String to, String subject, String templetname)  throws MessagingException {




        MimeMessage message=mailSender.createMimeMessage();
        MimeMessageHelper helper=new MimeMessageHelper(message,true);

        Context context=new Context();




        String htmlcontent=templateEngine.process(templetname,context);



        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlcontent,true);
        helper.setFrom("${spring.mail.username}");
        mailSender.send(message);






    }


}

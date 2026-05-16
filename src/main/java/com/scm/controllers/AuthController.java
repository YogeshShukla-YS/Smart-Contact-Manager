package com.scm.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.scm.entities.User;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.repositories.UserRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/verify-email")
    public String verifyEmail(
            @RequestParam("token") String token,
            HttpSession session) {

        // Token ke basis par user find karo
        User user = userRepo.findByEmailToken(token).orElse(null);

        // Agar user mil gaya
        if (user != null) {
            user.setEmailVerified(true);
            user.setEnabled(true);
            user.setEmailToken(null);
        
            userRepo.save(user);
        
            session.setAttribute("message", Message.builder()
                    .type(MessageType.green)
                    .content("Your email is verified. Now you can login.")
                    .build());
        
            return "success_page";
        }

        // Invalid token
        session.setAttribute("message", Message.builder()
                .type(MessageType.red)
                .content("Email not verified! Invalid or expired token.")
                .build());

        return "error_page";
    }
}
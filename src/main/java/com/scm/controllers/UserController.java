package com.scm.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.entities.User;
import com.scm.helpers.Helper;
import com.scm.services.ContactService;
import com.scm.services.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    private Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private ContactService contactService;

    // use dashboard
    @GetMapping("/dashboard")
    public String userDashboard(Model model, Authentication authentication) {
    
        String email = Helper.getEmailOfLoggedInUser(authentication);
        User user = userService.getUserByEmail(email);
    
        model.addAttribute("loggedInUser", user);
        model.addAttribute("totalContacts", contactService.getContactCountByUser(user));
        model.addAttribute("favoriteContacts", contactService.getFavoriteContactCountByUser(user));
    
        return "user/dashboard";
    }

    // user profile page
   @GetMapping("/profile")

   public String profile(Model model, Authentication authentication){

    System.out.println(authentication);

    if(authentication == null){

        return "redirect:/login";

    }

    return "user/profile";

}
}
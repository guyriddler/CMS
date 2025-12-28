package gov.circuitcourt.CMS.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@RequestMapping("/api/v1")
@Controller
public class LoginController {

    /* Handles user login after login form is submitted. */
    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        @RequestParam(value = "logout", required = false) String logout,
                        Model model, Principal principal) {

        if(error != null) {
            model.addAttribute("error", "Error: incorrect username or password, please try again.");
            System.out.println(error);
        }

        if(logout != null) {
            model.addAttribute("success", "User has successfully logged out.");
        }


        return "login";
    }

}

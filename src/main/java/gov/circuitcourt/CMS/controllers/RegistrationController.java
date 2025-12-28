package gov.circuitcourt.CMS.controllers;

import gov.circuitcourt.CMS.entities.Role;
import gov.circuitcourt.CMS.entities.User;
import gov.circuitcourt.CMS.repositories.IRoleRepository;
import gov.circuitcourt.CMS.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/v1")
public class RegistrationController {

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IRoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /* Creates new user object and opens create form for editing. */
    @GetMapping("/register")
    @Secured("ADMIN")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        List<Role> roles = (List<Role>) roleRepository.findAll();
        model.addAttribute("allRoles", roles);
        return "register";
    }

    /* Saves the newly crated user and opens updated user list. */
    @PostMapping("/register/save")
    @Secured("ADMIN")
    public String registerUser(@ModelAttribute("user") User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(true);

        user.setRoles(user.getRoles());

        userRepository.save(user);

        return "redirect:/api/v1/names/list";
    }

    /* Takes information form Edit User from and persists changes to database. */
    @PostMapping("/register/update")
    @Secured("ADMIN")
    public String updateUser(@ModelAttribute("user") User user, Model model, RedirectAttributes redirectAttributes) {

        /* Retrieves existing user information */
        User existingUser = userRepository.findByUsername(user.getUsername());

        /* Updates existing user information with new information, optionally updates password. */
        try {
            existingUser.setFname(user.getFname());
            existingUser.setLname(user.getLname());
            existingUser.setUsername(user.getUsername());
            existingUser.setRoles(user.getRoles());
            existingUser.setEnabled(user.isEnabled());

            if (!(user.getPassword() == null) && !(user.getPassword().isEmpty())) {
                existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
            }

            userRepository.save(existingUser);

            redirectAttributes.addFlashAttribute("message", "The User has been updated successfully!");
            redirectAttributes.addFlashAttribute("flashKind", "success");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            redirectAttributes.addFlashAttribute("flashKind", "alert");
        }

        return "redirect:/api/v1/users/list";
    }

    /* Brings up list of current users showing if they are enabled or not and letting you select user to edit. */
    @GetMapping("/users/list")
    @Secured("ADMIN")
    public String listUsers(Model model) {

        List<User> users = userRepository.findAll();

        model.addAttribute("users", users);

        return "user_list";
    }

    /* Brings up user form for editing selected user. */
    @GetMapping("/users/edit/{id}")
    @Secured("ADMIN")
    public String editUser(@PathVariable(name = "id") Long id, Model model) {
        Optional<User> user = userRepository.findById(id);
        model.addAttribute("user", user);

        List<Role> roles = (List<Role>) roleRepository.findAll();

        model.addAttribute("allRoles", roles);

        return "edit_user";
    }

    /* Deletes user. */
    @GetMapping("/users/delete/{id}")
    @Secured("ADMIN")
    public String deleteUser(@PathVariable(name = "id") Long id, Model model,
                             RedirectAttributes redirectAttributes) {

        try {
            userRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "The User has been deleted successfully!");
            redirectAttributes.addFlashAttribute("flashKind", "success");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }

        return "redirect:/api/v1/users/list";
    }

    @GetMapping("/access-denied")
    public String accessDenied(Model model) {
        return "error_403";
    }
}


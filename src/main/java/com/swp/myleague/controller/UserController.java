package com.swp.myleague.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.swp.myleague.model.entities.User;
import com.swp.myleague.model.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequestMapping(value = {"/user", "/user/"})
public class UserController {
    
    @Autowired
    UserService userService;

    @GetMapping("")
    public String getUser(Model model) {
        List<User> listUsers = userService.getUser();
        model.addAttribute("listUsers", listUsers);
        return "ManagementUser";
    }
    
    @GetMapping("/{userId}")
    public String getUserById(@PathVariable(name = "userId") String userId, Model model) {
        User user = userService.getUserById(userId);
        model.addAttribute("user", user);
        return "ManagementUser";
    }

    @PostMapping("")
    public String postUser(@RequestBody User entity, Model model) {
        userService.save(entity);
        model.addAttribute("message", "User created successfully");
        return "redirect:/user"; 
    }
    
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String uploadFile(@RequestParam(name = "file") MultipartFile multipartFile,
            @RequestParam(name = "userId") String userId,
            Model model) {
        
        userService.saveFile(multipartFile, userId);
        model.addAttribute("ava");
        return "";
    }
    

}

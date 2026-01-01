package com.crud.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import  com.crud.users.Usersrepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private Usersrepository repo;
    @PostMapping("{name}/{id}")
    public String addUser(@PathVariable String name ,@PathVariable Integer id){
        System.out.println(name+id);
        repo.setName(name,id);
        return "User added sucessfully";
    }
    @GetMapping("/getall")
    public Map<String,Integer > getAllusers(){
        return  repo.getAllusers();
    }
}

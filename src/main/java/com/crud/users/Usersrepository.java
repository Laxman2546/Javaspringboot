package com.crud.users;


import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class Usersrepository {
    private final Map<String,Integer> hm = new HashMap<>();
    private String name;
    private  int id;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
        addName(name,id);
    }
    public void setName(String name,int id) {
        this.name = name;
        this.id = id;
        addName(name,id);
    }
    public void addName(String name,int id){
        hm.put(name, id);
    }
    public Map<String,Integer> getAllusers(){
        return hm;
    }

}

package com.bootcamp.onlineschool.model;

import java.util.*;

public abstract class User {
    private String id;
    private String name;
    private String email;
    private int age;
    public abstract String getRole();
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge(){
        return age;
    }
    
    public void setAge(int age){
        if(age >= 16 && age <=100){
            this.age = age;
        }
        else{
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }
    
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".") 
        && email.endsWith("@school.edu");
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return String.format("User{id='%s', name='%s', email='%s'}", getId(), getName(), getEmail());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        return Objects.equals(getId(), user.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}


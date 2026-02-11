/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kumar
 */
public class RegisterModel {
    
    private String name = "";
    private String email = "";
    private String pwd = "";
    private String gender = "";
    private String phone_no = "";
    private String module = "";
    
    public RegisterModel(){
        
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setPwd(String pwd){
        this.pwd = pwd;
    }
    
    public String getPwd(){
        return pwd;
    }
    
    public void setGender(String gender){
        this.gender = gender;
    }
    
    public String getGender(){
        return gender;
    }
    
    public void setPhoneno(String phone_no){
        this.phone_no = phone_no;
    }
    
    public String getPhoneno(){
        return phone_no;
    } 
    
    public void setModule(String module){
        this.module = module;
    }
    
    public String getModule(){
        return module;
    }
}

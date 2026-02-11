/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author kumar
 */
public class ChangePasswordModel {
    
    private String old_pass = "";
    private String new_pass = "";
    private String confirm_pass="";
    
    public ChangePasswordModel(){
        
    }
    
    public String getOldPassword(){
        return old_pass;
    }
    public void setOldPassword(String old_pass){
        this.old_pass = old_pass;
    }
    
    public String getNewPassword(){
        return new_pass;
    }
    
    public void setNewPassword(String new_pass){
        this.new_pass = new_pass;
    }
    
    public String getConfirmPassword(){
        return confirm_pass;
    }
    
    public void setConfirmPassword(String confirm_pass){
        this.confirm_pass = confirm_pass;
    }
    
}

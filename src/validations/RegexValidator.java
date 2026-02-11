/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author kumar
 */
public class RegexValidator {
    
    private Pattern namePattern, emailPattern, pwdPattern, phonePattern;
    private Matcher nameMatcher, emailMatcher, pwdMatcher, phoneMatcher;
    
    String nameRegex = "^[a-zA-Z ]{3,30}$";
    String emailRegex = "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$";
    String pwdRegex = "^(?=.*[0-9])(?=.*[@#$%^&+=!]).{6,20}$";
    String phoneRegex = "^[0-9]{10}$";
    
    public RegexValidator(){
        namePattern = Pattern.compile(nameRegex);
        emailPattern = Pattern.compile(emailRegex,Pattern.CASE_INSENSITIVE);
        pwdPattern = Pattern.compile(pwdRegex);
        phonePattern = Pattern.compile(phoneRegex);
        
    };
    
    public boolean nameValidator(String name){
        nameMatcher = namePattern.matcher(name);
        return nameMatcher.matches();
    }
    
    public boolean emailValidator(String email){
        emailMatcher = emailPattern.matcher(email);
        return emailMatcher.matches();
    }
    
    public boolean pwdValidator(String pwd){
        pwdMatcher = pwdPattern.matcher(pwd);
        return pwdMatcher.matches();
    }
    public boolean phoneValidator(String phoneno){
        phoneMatcher = phonePattern.matcher(phoneno);
        return phoneMatcher.matches();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.io.InputStream;
import java.sql.Connection;
import java.util.Properties;
import java.sql.DriverManager;

/**
 *
 * @author kumar
 */
public class DbConnection {
    
    static Connection con;    
    static String driver_class, url, username, password;
    
    public static Connection getConnection(){
        
        try{
            
            Properties p = new Properties();
            
            InputStream is = DbConnection.class.getResourceAsStream("dbdetails.properties");
            if(is == null){
                System.out.println("Properties file not Found.");
                return null;
            }
            p.load(is);
            
            driver_class = p.getProperty("driver_class");
            url = p.getProperty("url");
            username = p.getProperty("username");
            password = p.getProperty("password");
            
        }catch(Exception e){
            System.out.println(e);
        }
        
        try{         
            Class.forName(driver_class);
            con = DriverManager.getConnection(url, username, password);       
        }catch(Exception e){
            System.out.println(e);
        }
        
        return con;
    }  
}

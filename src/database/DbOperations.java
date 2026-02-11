package database;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.LoginModel;
import model.RegisterModel;
import model.UpdateEmployeeModel;

/**
 *
 * @author kumar
 */


public class DbOperations {
    
    public static ResultSet login(LoginModel lm){
        
        ResultSet rs = null;
        try{
              Connection con = DbConnection.getConnection();
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/billing_software", "root", "root");
            String sql = "select * from register where email = ? and pwd = ? ";
            
            PreparedStatement p = con.prepareStatement(sql);
            p.setString(1,lm.getEmail());
            p.setString(2, lm.getPwd());
            
            rs = p.executeQuery();
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return rs;
    }
    
    public static boolean register(RegisterModel rm){
        
        int rs = 0;
        
        try(Connection con = DbConnection.getConnection()){
            String sql = "insert into register values(?,?,?,?,?,?);";
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, rm.getName());
            ps.setString(2, rm.getEmail());
            ps.setString(3, rm.getPwd());
            ps.setString(4, rm.getGender());
            ps.setString(5, rm.getPhoneno());
            ps.setString(6, rm.getModule());
            
            rs = ps.executeUpdate();
            

        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return rs>0;
    }
    
    
    public static ResultSet showEmployee(){
        
        ResultSet rs = null;
        
        try{
            Connection con = DbConnection.getConnection();
            String sql = "Select * from register where module = 'employee';";
            PreparedStatement ps = con.prepareStatement(sql);
            
            rs = ps.executeQuery();
            
            }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static ResultSet processEditEmployeeForm(UpdateEmployeeModel uem){
        
        ResultSet rs = null;
        
        try{
            Connection con = DbConnection.getConnection();
            
            PreparedStatement ps = con.prepareStatement("Select * from register where email = ?;");
            ps.setString(1, uem.getEmail());
            
            rs = ps.executeQuery();
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;   
    }
    
    public static int updateEmployeeDetails(RegisterModel rm){
        int rs = 0;
        try(Connection con = DbConnection.getConnection() ){
            String sql = "UPDATE register SET name = ? , pwd = ? , gender = ? , phone_no = ? where email = ?;";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rm.getName());
            ps.setString(2, rm.getPwd());
            ps.setString(3, rm.getGender());
            ps.setString(4, rm.getPhoneno());
            ps.setString(5, rm.getEmail());
            
            rs = ps.executeUpdate();
            if(rs==0){
                System.out.println("failed");
            }else{
                System.out.println("Sucess");
            }
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static int deleteEmployee(UpdateEmployeeModel uem){
        
        int rs = 0;
        
        try(Connection con = DbConnection.getConnection()){
            String sql = "DELETE from register where email = ?;";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, uem.getEmail());
            
            rs = ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static int addProduct(FileInputStream fis, String ... str){
        
        int rs = 0;
        
        try(Connection con = DbConnection.getConnection()){
            
            String sql = "insert into products values(?, ?, ?, ?, ?, ?);";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, str[0]);
            ps.setString(2, str[1]);
            ps.setString(3, str[2]);
            ps.setString(4, str[3]);
            ps.setString(5, str[4]);
            ps.setBinaryStream(6, fis);
            
            rs = ps.executeUpdate();          
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static ResultSet viewEditProduct(){
        
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            String sql = "Select * from products;";
            PreparedStatement ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    public static ResultSet updateProductForm(String p_id){
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            String sql = "Select * from products where product_id = ?;";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p_id);
            rs = ps.executeQuery();
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
        
        public static int deleteProduct(String p_id){
            int rs = 0;
            try{
                Connection con = DbConnection.getConnection();
                String sql = "delete from products where product_id= ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, p_id);
                
                 rs = ps.executeUpdate();
            }catch(Exception e){
                System.out.println(e);
            }
            return rs;
    }
        
    public static int updateProduct(FileInputStream fis, String... str){
        int rs = 0;
        
        try{
            Connection con = DbConnection.getConnection();
            String sql = "UPDATE products set product_name = ?, product_price = ?, product_category = ?, product_description = ? ,product_image = ?  where product_id = ?; ";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, str[1]);
            ps.setString(2, str[2]);
            ps.setString(3, str[3]);
            ps.setString(4, str[4]);
            ps.setBinaryStream(5, fis);
            ps.setString(6, str[0]);
            
            rs = ps.executeUpdate();
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static ResultSet isValidPassword(String old_pwd, String email){
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            
            String sql = "Select * from register where email = ? and pwd = ?;";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, old_pwd);
            
            rs = ps.executeQuery();
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static int changePassword(String new_pwd, String email){
        
        int rs = 0;
        try{
            Connection con = DbConnection.getConnection();
            String sql = "UPDATE register set pwd = ? where email =?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, new_pwd);
            ps.setString(2, email);
            
            rs = ps.executeUpdate();
            System.out.println(rs);
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static int updateMyProfile(String ... str){
        int status = 0;
        try{
            Connection con = DbConnection.getConnection();
            String sql = "UPDATE register set name = ?, phone_no = ? , gender = ? where email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, str[0]);
            ps.setString(2, str[3]);
            ps.setString(3, str[2]);
            ps.setString(4, str[1]);
            
            status = ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e);
        }
        return status;
    }
    
    public static ResultSet showCustomer(String ph_no){
        
        ResultSet rs = null;
        
        try{
            Connection con = DbConnection.getConnection();
            String sql = "Select * from register where phone_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ph_no);
            
            rs = ps.executeQuery();
            
        }catch(Exception e){
            System.out.println(e);
        }
        
        return rs;
    }
    
    public static int insertCustomerShoppingDetails(String customer_name, String customer_phno, String customer_products, String purchase_date, String purchase_time, String emp_email){
        int rs = 0;
        try{
            Connection con = DbConnection.getConnection();
            String sql = "Insert into customer_shopping_list values(?, ?, ?, ?, ?, ? );";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, customer_name);
            ps.setString(2, customer_phno);
            ps.setString(3, customer_products);
            ps.setString(4, purchase_date);
            ps.setString(5, purchase_time);
            ps.setString(6, emp_email);
            
            rs = ps.executeUpdate();
            
            
        }catch(Exception e){
            System.out.println(e);
        }
        return rs;
    }
    
    public static ResultSet showCustomerPurchaseDetails(String cust_phno){
        ResultSet rs = null;
        try{
            
            Connection con = DbConnection.getConnection();
            String sql = "Select * from customer_shopping_list where customer_phno = ?;";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cust_phno);
            
            rs = ps.executeQuery();
            
        }catch(Exception e){
            System.out.println(e);
        }
        
        return rs;
    }
}

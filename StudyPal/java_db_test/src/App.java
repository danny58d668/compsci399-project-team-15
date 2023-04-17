import java.sql.*;
   
public class App {  
   
    private Connection connect() {  
        // SQLite connection string  
        String url = "jdbc:sqlite:StudyPalDB.db";  
        Connection conn = null;  
        try {  
            conn = DriverManager.getConnection(url);  
        } catch (SQLException e) {  
            System.out.println(e.getMessage());  
        }  
        return conn;  
    }  
   
  
    public void selectAll(){  
        String sql = "SELECT * FROM courses";  
          
        try {  
            Connection conn = this.connect();  
            Statement stmt  = conn.createStatement();  
            ResultSet rs    = stmt.executeQuery(sql);  
              
            // loop through the result set  
            while (rs.next()) {  
                System.out.println(rs.getString("course_id") +  "\t" +   
                                   rs.getString("course_name"));  
            }  
        } catch (SQLException e) {  
            System.out.println(e.getMessage());  
        }  
    }  
      
     
 
    public static void main(String[] args) {  
        App app = new App();  
        app.selectAll();  
    }  
   
}  
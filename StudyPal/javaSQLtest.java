import java.sql.DriverManager;  
import java.sql.Connection;  
import java.sql.ResultSet;  
import java.sql.SQLException;  
import java.sql.Statement;  
   
public class SelectRecords {  
   
    private Connection connect() {  
        // SQLite connection string  
        String url = "StudyPalDB.db";  
        Connection conn = null;  
        try {  
            conn = DriverManager.getConnection(url);  
        } catch (SQLException e) {  
            System.out.println(e.getMessage());  
        }  
        return conn;  
    }  
   
  
    /* public void selectAll(){  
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
    }   */

    public List selectAll(){
        List<String> return_list = new ArrayList<>();

        String sql = "SELECT * FROM courses";  
        try {  
            Connection conn = this.connect();  
            Statement stmt  = conn.createStatement();  
            ResultSet rs    = stmt.executeQuery(sql);  
              
            // loop through the result set  
            while (rs.next()) {  
                List<String> sub_list = new ArrayList<>()
                sub_list.add(rs.getString("course_id"));
                sub_list.add(rs.getString("course_name"));
                return_list.add(sub_list);
            }
        return sub_list;

    } catch (SQLException e) {  
        System.out.println(e.getMessage());
    }
}
      
     
    /** 
     * @param args the command line arguments 
     */  
    public static void main(String[] args) {  
        SelectRecords app = new SelectRecords();  
        app.selectAll();  
    }  
   
}  
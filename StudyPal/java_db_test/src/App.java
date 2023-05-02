import java.sql.*;
import java.util.ArrayList;

/* TO DO

- Return username, gender, birthday/age with email input

*/

;
public class App {

    private Connection connect() {
        // Creates connection to SQL DB - DO NOT REMOVE
        String url = "jdbc:sqlite:StudyPalDB.db";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    public ArrayList<ArrayList<String>> selectAll() {
        // Function that selects all Courses from the DB and returns them as a nested
        // list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();

        String sql = "SELECT * FROM courses";
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                ArrayList<String> sub_list = new ArrayList<>();
                sub_list.add(rs.getString("course_id"));
                sub_list.add(rs.getString("course_name"));
                return_list.add(sub_list);
            }
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }

    public ArrayList<ArrayList<String>> selectLike(String input) {
        // Function to select courses based off of user input, takes a single string as
        // input and returns nested list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();
        String sql = String.format("SELECT * FROM courses WHERE courses.course_id LIKE '%%%s%%'", input);
        System.out.print(sql);
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                ArrayList<String> sub_list = new ArrayList<>();
                sub_list.add(rs.getString("post_id"));
                sub_list.add(rs.getString("user_id"));
                sub_list.add(rs.getString("subject"));
                sub_list.add(rs.getString("description"));
                return_list.add(sub_list);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }

    public ArrayList<ArrayList<String>> findPosts(String input) {
        // Function to select posts based off of user input, takes a single string as
        // input and returns nested list
        ArrayList<ArrayList<String>> return_list = new ArrayList<>();
        String sql = String.format("SELECT * FROM posts WHERE posts.course_id LIKE '%%%s%%'", input);
        System.out.print(sql);
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // loop through the result set
            while (rs.next()) {
                ArrayList<String> sub_list = new ArrayList<>();
                sub_list.add(rs.getString("course_id"));
                sub_list.add(rs.getString("course_name"));
                return_list.add(sub_list);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }

    public boolean findUser(String input) {
        // Function to find whether a user has been created or not, takes user email as
        // input and returns True or False Bool
        String sql = String.format("SELECT EXISTS(SELECT 1 FROM users WHERE user_email='%s')", input);
        // System.out.print(sql);
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            Boolean boolReturn = rs.getBoolean(1);
            conn.close();
            return (boolReturn);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public ArrayList<String> getUser(String input) {
        // Function to get user data, takes user email as input and outputs username, birthday/age, and gender
        String sql = String.format("SELECT user_id, gender, birthday FROM users WHERE user_email='%s'", input);
        // System.out.print(sql);
        ArrayList<String> return_list = new ArrayList<>();
        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                return_list.add(rs.getString("user_id"));
                return_list.add(rs.getString("gender"));
                return_list.add(rs.getString("birthday"));
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return return_list;
    }

    public Boolean addUser(String username, String email) {
        // Function to add user to the db
        String sql = String.format("INSERT INTO users VALUES ('%s', '%s')", username, email);
        System.out.print(sql);
        try {
            if (findUser(email) == false) {
                Connection conn = this.connect();
                conn.setAutoCommit(false);
                Statement stmt = conn.createStatement();
                stmt.execute(sql);
                conn.commit();
                conn.close();
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public static void main(String[] args) {
        App app = new App();

        // Test selectAll()
        System.out.println("selectAll Test");
        ArrayList<ArrayList<String>> selectAll_result = app.selectAll();
        System.out.println(selectAll_result);
        System.out.println();

        // Test selectLike(String input)
        System.out.println("selectLike Test");
        String selectLike_input = "COMPSCI";
        ArrayList<ArrayList<String>> selectLike_result = app.selectLike(selectLike_input);
        System.out.println(selectLike_result);
        System.out.println();

        // Test findUser(String email)
        System.out.println("findUser Test");
        String findUser_input = "testuser@aucklanduni.ac.nz";
        boolean findUser_result = app.findUser(findUser_input);
        System.out.println(findUser_result);
        String findUser_input2 = "fakeuser@aucklanduni.ac.nz";
        boolean findUser_result2 = app.findUser(findUser_input2);
        System.out.println(findUser_result2);
        System.out.println();

        // Test addUser(String username, String email)
        System.out.println("addUser Test");
        boolean addUser_result = app.addUser("testUser2", "testuser2@aucklanduni.ac.nz");
        System.out.println(addUser_result);
        boolean addUser_result2 = app.addUser("testUser3", "testuser3@aucklanduni.ac.nz");
        System.out.println(addUser_result2);
        boolean addUser_result3 = app.addUser("testUser2", "testuser2@aucklanduni.ac.nz");
        System.out.println(addUser_result3);
        System.out.println();

        // Test getUser(String email)
        System.out.println("getUser Test");
        ArrayList<String> getUser_result = app.getUser("testuser@aucklanduni.ac.nz");
        System.out.println(getUser_result);
    }

}
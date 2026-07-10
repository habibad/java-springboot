import java.sql.*;

public class DatabaseDemo {
    public static void main(String[] args) throws Exception {
       /* import jdbc;
        load driver;
        register driver;
        connection create;
        create statement;
        statement executes;
        close;*/
        Class.forName("org.postgresql.Driver");
        String url = "jdbc:postgresql://localhost:5432/demo";
        String userName = "postgres";
        String pass  = "Admin66@@55@@";
//        String data = "insert into student(sid, name, marks) values(103,'alif', 80)";
        String fetchData = "select * from student";

        Connection conn = DriverManager.getConnection(url,userName,pass);
        System.out.println("connection established");
        Statement st = conn.createStatement();
//        boolean insertData = st.execute(data);
        ResultSet rs = st.executeQuery(fetchData);
        while (rs.next()) {
            System.out.println("student id: " + rs.getString("sid"));
            System.out.println("Student name: " + rs.getString("name"));
            System.out.println("Student Marks:" + rs.getString("marks"));
        }
        conn.close();
        System.out.println("database connection closed");
    }
}

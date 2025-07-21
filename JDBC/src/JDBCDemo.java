import java.sql.*;
// import package done

public class JDBCDemo {
    public static void main(String[] args) {
        /*
            import package
            load and register driver
            create connection
            create statement
            execute statement
            process the results
            close
        */

        // load and register done
        try {
            Class.forName("org.postgresql.Driver"); // it is optional from jdbc4
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        String url = "jdbc:postgresql://localhost:5432/Demo";
        String user = "postgres";
        String password = "chary";
        String sql = "select * from \"Student\" ";

        // creating connection

       /* try {
            Connection conn = DriverManager.getConnection(url,user,password);
            System.out.println("Connection Established");
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
//            System.out.println(rs.next());
            while (rs.next()){
                System.out.println(rs.getString("id") + " " + rs.getString("name") + " " + rs.getString("marks"));
                System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3));
            }

            conn.close();
            st.close();
            rs.close();
            System.out.println("Connection Closed");
        } catch (SQLException e) {
            e.printStackTrace();
        }*/
        // Using prepareStatement

        sql = "insert into \"Student\" values (?,?,?) ";
        int id = 101 ;
        String name = "Yashoda Adarsh";
        int marks = 98;
        try(
                Connection con = DriverManager.getConnection(url,user,password);
                PreparedStatement st = con.prepareStatement(sql);
           ){
                st.setInt(1,id);
                st.setString(2,name);
                st.setInt(3,marks);
                st.executeUpdate();
                System.out.println("Inserted Sucessfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}

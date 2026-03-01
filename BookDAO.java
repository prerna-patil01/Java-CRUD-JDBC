import java.sql.*;

public class BookDAO {

    public void insertBook(String title,String author,double price) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql="INSERT INTO books(title,author,price) VALUES(?,?,?)";

        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1,title);
        ps.setString(2,author);
        ps.setDouble(3,price);

        ps.executeUpdate();
        System.out.println("Book Inserted!");
    }

    public void viewBooks() throws Exception {

        Connection con=DBConnection.getConnection();
        Statement st=con.createStatement();

        ResultSet rs=st.executeQuery("SELECT * FROM books");

        while(rs.next()){
            System.out.println(
                rs.getInt(1)+" | "+
                rs.getString(2)+" | "+
                rs.getString(3)+" | "+
                rs.getDouble(4));
        }
    }

    public void deleteBook(int id) throws Exception {

        Connection con=DBConnection.getConnection();

        PreparedStatement ps=
            con.prepareStatement("DELETE FROM books WHERE id=?");

        ps.setInt(1,id);
        ps.executeUpdate();

        System.out.println("Book Deleted!");
    }
}
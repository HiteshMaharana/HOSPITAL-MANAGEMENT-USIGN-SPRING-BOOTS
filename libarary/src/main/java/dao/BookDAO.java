package dao;

import model.Book;
import model.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // ADD BOOK
    public void addBook(Book book){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "insert into books(title,author) values(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    // DELETE BOOK
    public void deleteBook(int id){

        try{

            Connection con = DBConnection.getConnection();

            String sql = "delete from books where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    // GET ALL BOOKS
    public List<Book> getAllBooks(){

        List<Book> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            String sql = "select * from books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Book b = new Book();

                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setIssuedTo(rs.getString("issued_to"));

                list.add(b);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }


    // ISSUE BOOK (1 BOOK PER USER)
    public boolean issueBook(String username){

        boolean issued = false;

        try{

            Connection con = DBConnection.getConnection();

            String check = "select * from books where issued_to=?";

            PreparedStatement ps = con.prepareStatement(check);
            ps.setString(1,username);

            ResultSet rs = ps.executeQuery();

            if(!rs.next()){

                String sql = "update books set issued_to=? where issued_to is null limit 1";

                PreparedStatement ps2 = con.prepareStatement(sql);

                ps2.setString(1,username);

                ps2.executeUpdate();

                issued = true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return issued;
    }
}
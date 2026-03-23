package dao;

import model.DBConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    public User login(String username,String password){

        User user=null;

        try{

            Connection con=DBConnection.getConnection();

            String sql="select * from users where username=? and password=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                user=new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setRole(rs.getString("role"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return user;
    }

    public void deleteUser(int id){

        try{

            Connection con=DBConnection.getConnection();

            String sql="delete from users where id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
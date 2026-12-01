package dao;

import database.DBConnection;
import model.User;
import util.PasswordUtil;
import java.sql.*;

public class UserDAO {
    public boolean emailExists(String email) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE email=?";
        try (Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,email); return p.executeQuery().next(); }
    }
    public boolean create(User u) throws SQLException {
        String sql="INSERT INTO users(full_name,email,phone,department,semester,password,security_question,security_answer,role) VALUES(?,?,?,?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,u.getFullName()); p.setString(2,u.getEmail()); p.setString(3,u.getPhone()); p.setString(4,u.getDepartment()); p.setString(5,u.getSemester());
            p.setString(6,PasswordUtil.hash(u.getPassword())); p.setString(7,u.getSecurityQuestion()); p.setString(8,PasswordUtil.hash(u.getSecurityAnswer().trim().toLowerCase())); p.setString(9,u.getRole()); return p.executeUpdate()==1;
        }
    }
    public User authenticate(String email, String password) throws SQLException {
        String sql="SELECT * FROM users WHERE email=? AND password=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,email); p.setString(2,PasswordUtil.hash(password)); try(ResultSet r=p.executeQuery()) { return r.next()?map(r):null; } }
    }
    public User findByEmail(String email) throws SQLException {
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE email=?")) { p.setString(1,email); try(ResultSet r=p.executeQuery()) { return r.next()?map(r):null; } }
    }
    public boolean resetPassword(String email,String answer,String password) throws SQLException {
        String sql="UPDATE users SET password=? WHERE email=? AND security_answer=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,PasswordUtil.hash(password)); p.setString(2,email); p.setString(3,PasswordUtil.hash(answer.trim().toLowerCase())); return p.executeUpdate()==1; }
    }
    public boolean changePassword(int id,String oldPass,String newPass) throws SQLException {
        String sql="UPDATE users SET password=? WHERE user_id=? AND password=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,PasswordUtil.hash(newPass)); p.setInt(2,id); p.setString(3,PasswordUtil.hash(oldPass)); return p.executeUpdate()==1; }
    }
    private User map(ResultSet r) throws SQLException { User u=new User(); u.setUserId(r.getInt("user_id")); u.setFullName(r.getString("full_name")); u.setEmail(r.getString("email")); u.setPhone(r.getString("phone")); u.setDepartment(r.getString("department")); u.setSemester(r.getString("semester")); u.setSecurityQuestion(r.getString("security_question")); u.setRole(r.getString("role")); return u; }
}

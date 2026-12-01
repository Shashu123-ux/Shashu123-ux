package service;

import dao.UserDAO;
import model.User;
import util.ValidationUtil;
import java.sql.SQLException;

public class AuthenticationService {
    private final UserDAO users=new UserDAO();
    public User login(String email,String password)throws SQLException { if(!ValidationUtil.isEmail(email)||ValidationUtil.isBlank(password)) throw new IllegalArgumentException("Enter a valid email and password."); return users.authenticate(email.trim(),password); }
    public void register(User u)throws SQLException { if(ValidationUtil.isBlank(u.getFullName())||!ValidationUtil.isEmail(u.getEmail())||!ValidationUtil.isPhone(u.getPhone())||ValidationUtil.isBlank(u.getDepartment())||ValidationUtil.isBlank(u.getSemester())||ValidationUtil.isBlank(u.getSecurityQuestion())||ValidationUtil.isBlank(u.getSecurityAnswer())) throw new IllegalArgumentException("Please complete all fields with valid information.");String err=ValidationUtil.passwordError(u.getPassword());if(err!=null)throw new IllegalArgumentException(err);if(users.emailExists(u.getEmail().trim()))throw new IllegalArgumentException("An account already exists with this email.");u.setEmail(u.getEmail().trim());u.setRole("Student");users.create(u); }
    public User findUser(String email)throws SQLException{return users.findByEmail(email.trim());}
    public boolean reset(String email,String answer,String password)throws SQLException{String e=ValidationUtil.passwordError(password);if(e!=null)throw new IllegalArgumentException(e);return users.resetPassword(email.trim(),answer,password);}
    public boolean change(int id,String oldP,String newP)throws SQLException{String e=ValidationUtil.passwordError(newP);if(e!=null)throw new IllegalArgumentException(e);return users.changePassword(id,oldP,newP);}
}

package dao;

import database.DBConnection;
import java.sql.*;
import java.util.*;

public class RegistrationDAO {
    public String register(int userId,int eventId)throws SQLException {
        try(Connection c=DBConnection.getConnection()) { c.setAutoCommit(false); try {
            if(exists(c,userId,eventId)) return "You are already registered for this event.";
            String status; try(PreparedStatement p=c.prepareStatement("SELECT capacity,status,(SELECT COUNT(*) FROM registrations WHERE event_id=?) registered FROM events WHERE event_id=? FOR UPDATE")){p.setInt(1,eventId);p.setInt(2,eventId);try(ResultSet r=p.executeQuery()){if(!r.next())return "Event was not found."; status=r.getString("status"); if(!"Active".equals(status))return "This event is not open for registration."; if(r.getInt("registered")>=r.getInt("capacity"))return "This event is already full.";}}
            try(PreparedStatement p=c.prepareStatement("INSERT INTO registrations(user_id,event_id) VALUES(?,?)")){p.setInt(1,userId);p.setInt(2,eventId);p.executeUpdate();} c.commit();return null;
        } catch(SQLException ex){c.rollback();throw ex;} finally{c.setAutoCommit(true);} }
    }
    public boolean cancel(int userId,int eventId)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM registrations WHERE user_id=? AND event_id=?")){p.setInt(1,userId);p.setInt(2,eventId);return p.executeUpdate()==1;}}
    public List<Object[]> registrationsFor(int userId)throws SQLException{List<Object[]> rows=new ArrayList<>();String s="SELECT r.registration_id,e.event_id,e.event_name,e.category,e.venue,e.event_date,e.event_time,r.attendance_status FROM registrations r JOIN events e ON e.event_id=r.event_id WHERE r.user_id=? ORDER BY e.event_date";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,userId);try(ResultSet r=p.executeQuery()){while(r.next())rows.add(new Object[]{r.getInt(1),r.getInt(2),r.getString(3),r.getString(4),r.getString(5),r.getDate(6),r.getTime(7),r.getString(8)});}}return rows;}
    public int countForUser(int id)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM registrations WHERE user_id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}}}
    private boolean exists(Connection c,int u,int e)throws SQLException{try(PreparedStatement p=c.prepareStatement("SELECT 1 FROM registrations WHERE user_id=? AND event_id=?")){p.setInt(1,u);p.setInt(2,e);return p.executeQuery().next();}}
}

package dao;

import database.DBConnection;
import model.Event;
import java.sql.*;
import java.util.*;

public class EventDAO {
    /** Retrieves one complete event record, including its description. */
    public Event findById(int eventId) throws SQLException {
        String sql = "SELECT * FROM events WHERE event_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, eventId);
            try (ResultSet r = p.executeQuery()) { return r.next() ? map(r) : null; }
        }
    }
    public List<Event> findAll(String search,String category) throws SQLException {
        List<Event> list=new ArrayList<>(); String sql="SELECT * FROM events WHERE (event_name LIKE ? OR venue LIKE ? OR organizer LIKE ?) AND (?='' OR category=?) ORDER BY event_date,event_time";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { String term="%"+(search==null?"":search.trim())+"%"; p.setString(1,term);p.setString(2,term);p.setString(3,term);p.setString(4,category==null?"":category);p.setString(5,category==null?"":category); try(ResultSet r=p.executeQuery()){while(r.next())list.add(map(r));} } return list;
    }
    public boolean save(Event e) throws SQLException { return e.getEventId()==0 ? insert(e) : update(e); }
    private boolean insert(Event e) throws SQLException { String s="INSERT INTO events(event_name,description,category,venue,event_date,event_time,organizer,capacity,status) VALUES(?,?,?,?,?,?,?,?,?)"; try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){bind(p,e);return p.executeUpdate()==1;} }
    private boolean update(Event e) throws SQLException { String s="UPDATE events SET event_name=?,description=?,category=?,venue=?,event_date=?,event_time=?,organizer=?,capacity=?,status=? WHERE event_id=?"; try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){bind(p,e);p.setInt(10,e.getEventId());return p.executeUpdate()==1;} }
    public boolean delete(int id) throws SQLException { try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM events WHERE event_id=?")){p.setInt(1,id);return p.executeUpdate()==1;} }
    public int count() throws SQLException { return scalar("SELECT COUNT(*) FROM events"); }
    public int activeCount() throws SQLException { return scalar("SELECT COUNT(*) FROM events WHERE status='Active'"); }
    private int scalar(String s) throws SQLException {try(Connection c=DBConnection.getConnection();Statement st=c.createStatement();ResultSet r=st.executeQuery(s)){r.next();return r.getInt(1);}}
    private void bind(PreparedStatement p,Event e)throws SQLException{p.setString(1,e.getEventName());p.setString(2,e.getDescription());p.setString(3,e.getCategory());p.setString(4,e.getVenue());p.setDate(5,java.sql.Date.valueOf(e.getEventDate()));p.setTime(6,Time.valueOf(e.getEventTime()));p.setString(7,e.getOrganizer());p.setInt(8,e.getCapacity());p.setString(9,e.getStatus());}
    private Event map(ResultSet r)throws SQLException{Event e=new Event();e.setEventId(r.getInt("event_id"));e.setEventName(r.getString("event_name"));e.setDescription(r.getString("description"));e.setCategory(r.getString("category"));e.setVenue(r.getString("venue"));e.setEventDate(r.getDate("event_date").toLocalDate());e.setEventTime(r.getTime("event_time").toLocalTime());e.setOrganizer(r.getString("organizer"));e.setCapacity(r.getInt("capacity"));e.setStatus(r.getString("status"));return e;}
}

package model;

import java.time.LocalDateTime;
public class Registration {
    private int registrationId, userId, eventId; private LocalDateTime registrationDate; private String attendanceStatus;
    public int getRegistrationId() { return registrationId; } public void setRegistrationId(int v) { registrationId = v; }
    public int getUserId() { return userId; } public void setUserId(int v) { userId = v; }
    public int getEventId() { return eventId; } public void setEventId(int v) { eventId = v; }
    public LocalDateTime getRegistrationDate() { return registrationDate; } public void setRegistrationDate(LocalDateTime v) { registrationDate = v; }
    public String getAttendanceStatus() { return attendanceStatus; } public void setAttendanceStatus(String v) { attendanceStatus = v; }
}

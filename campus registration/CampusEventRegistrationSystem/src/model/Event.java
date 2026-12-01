package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private int eventId, capacity; private String eventName, description, category, venue, organizer, status;
    private LocalDate eventDate; private LocalTime eventTime;
    public int getEventId() { return eventId; } public void setEventId(int v) { eventId = v; }
    public int getCapacity() { return capacity; } public void setCapacity(int v) { capacity = v; }
    public String getEventName() { return eventName; } public void setEventName(String v) { eventName = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getVenue() { return venue; } public void setVenue(String v) { venue = v; }
    public String getOrganizer() { return organizer; } public void setOrganizer(String v) { organizer = v; }
    public String getStatus() { return status; } public void setStatus(String v) { status = v; }
    public LocalDate getEventDate() { return eventDate; } public void setEventDate(LocalDate v) { eventDate = v; }
    public LocalTime getEventTime() { return eventTime; } public void setEventTime(LocalTime v) { eventTime = v; }
}

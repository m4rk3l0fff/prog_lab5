package lab5.common.models;

import java.io.Serializable;

/**
 * Класс события, связанного с билетом.
 */
public class Event implements Serializable {
    private long id; // Поле > 0, Unique, Auto-gen
    private String name; // Not null, Not empty
    private long ticketsCount; // > 0
    private EventType eventType; // Not null

    public Event(long id, String name, long ticketsCount, EventType eventType) {
        this.id = id;
        this.name = name;
        this.ticketsCount = ticketsCount;
        this.eventType = eventType;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public long getTicketsCount() { return ticketsCount; }
    public EventType getEventType() { return eventType; }

    @Override
    public String toString() { return String.format("%s (ID:%d, Count:%d)", name, id, ticketsCount); }
}

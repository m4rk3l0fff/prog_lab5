package lab5.common.models;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Основной класс модели Ticket.
 */
public class Ticket implements Comparable<Ticket>, Serializable {
    private Long id; // Not null, > 0, Unique, Auto-gen
    private String name; // Not null, Not empty
    private Coordinates coordinates; // Not null
    private java.time.LocalDate creationDate; // Not null, Auto-gen
    private float price; // > 0
    private TicketType type; // Nullable
    private Event event; // Nullable

    public Ticket(Long id, String name, Coordinates coordinates, float price, TicketType type, Event event) {
        this(id, name, coordinates, LocalDate.now(), price, type, event);
    }

    public Ticket(Long id, String name, Coordinates coordinates, LocalDate creationDate, float price, TicketType type, Event event) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.price = price;
        this.type = type;
        this.event = event;
    }

    /**
     * Сравнение билетов по умолчанию (по цене).
     */
    @Override
    public int compareTo(Ticket other) {
        return Float.compare(this.price, other.price);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public float getPrice() { return price; }
    public Event getEvent() { return event; }
    public Coordinates getCoordinates() { return coordinates; }
    public TicketType getType() { return type; }
    public LocalDate getCreationDate() { return creationDate; }

    @Override
    public String toString() {
        return String.format("Ticket[ID:%d, Name:%s, Price:%.2f, Type:%s, Event:%s]",
                id, name, price, type, (event != null ? event.getName() : "None"));
    }
}

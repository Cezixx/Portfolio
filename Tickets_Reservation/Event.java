import java.time.LocalDate;

public class Event {

    private final String id;
    private String title;
    private LocalDate eventDate;
    private double ticketPrice;
    private final int totalSeats;
    private int availableSeats;

    public Event(String id, String title, LocalDate eventDate, double ticketPrice, int totalSeats, int availableSeats) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID wydarzenia nie może być puste.");
        }

        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Całkowita liczba miejsc musi być większa od zera.");
        }
        this.id = id.trim(); this.title = title; this.eventDate = eventDate; this.ticketPrice = ticketPrice; this.totalSeats = totalSeats; this.availableSeats = availableSeats;

    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Tytuł wydarzenia nie może być pusty.");
        }
        this.title = title.trim();
    }


    public LocalDate getEventDate() {
        return this.eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        if (eventDate == null) {
            throw new IllegalArgumentException("Data wydarzenia nie może być pusta.");
        }
        this.eventDate = eventDate;
    }

    public double getTicketPrice() {
        return this.ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Cena biletu musi być większa od zera.");
        }
        this.ticketPrice = ticketPrice;
    }

    public int getTotalSeats() {
        return this.totalSeats;
    }

    public int getAvailableSeats() {
        return this.availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats < 0 || availableSeats > this.totalSeats) {
            throw new IllegalArgumentException("Liczba wolnych miejsc musi mieścić się w zakresie 0.." + this.totalSeats + ".");
        }
        this.availableSeats = availableSeats;
    }

    @Override 
    public String toString() {
        return String.format(
           "Wydarzenie [ID: %s] %s | Data: %s | Cena: %.2f zł | Wolne miejsca: %d/%d",
           this.id,
           this.title,
           this.eventDate,
           this.ticketPrice,
           this.availableSeats,
           this.totalSeats
        );
    }

}
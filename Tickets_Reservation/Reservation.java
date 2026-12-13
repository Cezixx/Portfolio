import java.time.LocalDate;

public class Reservation {
    private final String id;
    private final Event event;
    private final Customer customer;
    private final int seatCount;
    private final double totalPrice;
    private final LocalDate reservationDate;
    private boolean active;

    public Reservation(
            String id,
            Event event,
            Customer customer,
            int seatCount,
            double totalPrice,
            LocalDate reservationDate,
            boolean active
    ) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID rezerwacji nie może być puste.");
        }
        if (event == null || customer == null) {
            throw new IllegalArgumentException("Rezerwacja musi posiadać wydarzenie oraz klienta.");
        }
        if (seatCount <= 0) {
            throw new IllegalArgumentException("Liczba zarezerwowanych miejsc musi być większa od zera.");
        }
        if (totalPrice < 0) {
            throw new IllegalArgumentException("Łączna kwota rezerwacji nie może być ujemna.");
        }
        if (reservationDate == null) {
            throw new IllegalArgumentException("Data rezerwacji nie może być pusta.");
        }

        this.id = id.trim();
        this.event = event;
        this.customer = customer;
        this.seatCount = seatCount;
        this.totalPrice = totalPrice;
        this.reservationDate = reservationDate;
        this.active = active;
    }

    public String getId() {
        return this.id;
    }

    public Event getEvent() {
        return this.event;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public int getSeatCount() {
        return this.seatCount;
    }

    public double getTotalPrice() {
        return this.totalPrice;
    }

    public LocalDate getReservationDate() {
        return this.reservationDate;
    }

    public boolean getActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String status = this.active ? "AKTYWNA" : "ANULOWANA";
        String eventTitle = this.event != null ? this.event.getTitle() : "brak";
        String customerName = this.customer != null ? this.customer.getFullName() : "brak";

        return String.format(
                "Rezerwacja [ID: %s] [%s] | Wydarzenie: %s | Klient: %s | Bilety: %d | Kwota: %.2f zł | Data: %s",
                this.id,
                status,
                eventTitle,
                customerName,
                this.seatCount,
                this.totalPrice,
                this.reservationDate
        );
    }
}
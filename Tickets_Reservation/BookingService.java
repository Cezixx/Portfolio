import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private final List<Customer> customerList = new ArrayList<>();
    private final List<Event> eventList = new ArrayList<>();
    private final List<Reservation> reservationList = new ArrayList<>();

    public void registerCustomer(String id, String fullName, String email) {
        if (isBlank(id)) {
            System.out.println("Błąd: ID klienta jest wymagane.");
            return;
        }
        if (findCustomerById(id) != null) {
            System.out.println("Błąd: klient o ID '" + id.trim() + "' już istnieje.");
            return;
        }

        try {
            Customer customer = new Customer(id, fullName, email);
            customerList.add(customer);
            System.out.println("Zarejestrowano klienta: " + customer.getFullName() + " (ID: " + customer.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("Błąd rejestracji klienta: " + e.getMessage());
        }
    }

    public void addEvent(String id, String title, LocalDate eventDate, double ticketPrice, int totalSeats) {
        if (isBlank(id)) {
            System.out.println("Błąd: ID wydarzenia jest wymagane.");
            return;
        }
        if (findEventById(id) != null) {
            System.out.println("Błąd: wydarzenie o ID '" + id.trim() + "' już istnieje.");
            return;
        }

        try {
            Event event = new Event(id, title, eventDate, ticketPrice, totalSeats, totalSeats);
            eventList.add(event);
            System.out.println("Dodano wydarzenie: " + event.getTitle() + " (ID: " + event.getId() + ")");
        } catch (IllegalArgumentException e) {
            System.out.println("Błąd dodawania wydarzenia: " + e.getMessage());
        }
    }

    public void reserveTickets(String reservationId, String customerId, String eventId, int seatCount) {
        if (isBlank(reservationId)) {
            System.out.println("Błąd: ID rezerwacji jest wymagane.");
            return;
        }
        if (findReservationById(reservationId) != null) {
            System.out.println("Błąd: rezerwacja o ID '" + reservationId.trim() + "' już istnieje.");
            return;
        }

        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Błąd: nie znaleziono klienta o ID '" + customerId + "'.");
            return;
        }

        Event event = findEventById(eventId);
        if (event == null) {
            System.out.println("Błąd: nie znaleziono wydarzenia o ID '" + eventId + "'.");
            return;
        }

        if (event.getEventDate().isBefore(LocalDate.now())) {
            System.out.println("Błąd: nie można zarezerwować biletów na wydarzenie, które już się odbyło (" + event.getEventDate() + ").");
            return;
        }

        if (seatCount <= 0) {
            System.out.println("Błąd: liczba biletów musi być większa od zera.");
            return;
        }

        if (seatCount > event.getAvailableSeats()) {
            System.out.printf(
                    "Błąd: za mało wolnych miejsc. Dostępne: %d, żądane: %d.%n",
                    event.getAvailableSeats(),
                    seatCount
            );
            return;
        }

        double totalPrice = seatCount * event.getTicketPrice();
        event.setAvailableSeats(event.getAvailableSeats() - seatCount);

        Reservation reservation = new Reservation(
                reservationId.trim(),
                event,
                customer,
                seatCount,
                totalPrice,
                LocalDate.now(),
                true
        );
        reservationList.add(reservation);

        System.out.printf(
                "Zarezerwowano %d bilet(y) na '%s' dla %s | Kwota: %.2f zł (ID: %s)%n",
                seatCount,
                event.getTitle(),
                customer.getFullName(),
                totalPrice,
                reservation.getId()
        );
    }

    public void cancelReservation(String reservationId) {
        Reservation reservation = findReservationById(reservationId);
        if (reservation == null) {
            System.out.println("Błąd: nie znaleziono rezerwacji o ID '" + reservationId + "'.");
            return;
        }
        if (!reservation.getActive()) {
            System.out.println("Błąd: ta rezerwacja jest już anulowana.");
            return;
        }

        Event event = reservation.getEvent();
        event.setAvailableSeats(event.getAvailableSeats() + reservation.getSeatCount());
        reservation.setActive(false);

        System.out.printf(
                "Anulowano rezerwację ID '%s'. Przywrócono %d miejsc(a) dla wydarzenia '%s'.%n",
                reservation.getId(),
                reservation.getSeatCount(),
                event.getTitle()
        );
    }

    public void printCustomers() {
        if (customerList.isEmpty()) {
            System.out.println("Brak zarejestrowanych klientów.");
            return;
        }
        System.out.println("=== ZAREJESTROWANI KLIENCI ===");
        for (Customer customer : customerList) {
            System.out.println(customer);
        }
    }

    public void printEvents(boolean onlyWithAvailableSeats) {
        System.out.println(onlyWithAvailableSeats ? "=== WYDARZENIA Z WOLNYMI MIEJSCAMI ===" : "=== WSZYSTKIE WYDARZENIA ===");
        boolean found = false;
        for (Event event : eventList) {
            if (!onlyWithAvailableSeats || event.getAvailableSeats() > 0) {
                System.out.println(event);
                found = true;
            }
        }
        if (!found) {
            System.out.println(onlyWithAvailableSeats
                    ? "Brak wydarzeń z wolnymi miejscami."
                    : "Brak wydarzeń w systemie.");
        }
    }

    public void printReservations(boolean onlyActive) {
        System.out.println(onlyActive ? "=== AKTYWNE REZERWACJE ===" : "=== WSZYSTKIE REZERWACJE ===");
        boolean found = false;
        for (Reservation reservation : reservationList) {
            if (!onlyActive || reservation.getActive()) {
                System.out.println(reservation);
                found = true;
            }
        }
        if (!found) {
            System.out.println(onlyActive
                    ? "Brak aktywnych rezerwacji."
                    : "Brak rezerwacji w historii.");
        }
    }

    public Customer findCustomerById(String id) {
        if (id == null) {
            return null;
        }
        for (Customer customer : customerList) {
            if (customer.getId().equalsIgnoreCase(id.trim())) {
                return customer;
            }
        }
        return null;
    }

    public Event findEventById(String id) {
        if (id == null) {
            return null;
        }
        for (Event event : eventList) {
            if (event.getId().equalsIgnoreCase(id.trim())) {
                return event;
            }
        }
        return null;
    }

    public Reservation findReservationById(String id) {
        if (id == null) {
            return null;
        }
        for (Reservation reservation : reservationList) {
            if (reservation.getId().equalsIgnoreCase(id.trim())) {
                return reservation;
            }
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookingService service = new BookingService();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Wybierz opcję: ");

            switch (choice) {
                case 1 -> handleRegisterCustomer(scanner, service);
                case 2 -> handleAddEvent(scanner, service);
                case 3 -> handleReserveTickets(scanner, service);
                case 4 -> handleCancelReservation(scanner, service);
                case 5 -> service.printEvents(true);
                case 6 -> service.printEvents(false);
                case 7 -> service.printCustomers();
                case 8 -> service.printReservations(true);
                case 9 -> service.printReservations(false);
                case 0 -> {
                    running = false;
                    System.out.println("Zamykanie systemu rezerwacji. Do zobaczenia!");
                }
                default -> System.out.println("Nieznana opcja menu. Spróbuj ponownie.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== SYSTEM REZERWACJI BILETÓW ===");
        System.out.println("1. Zarejestruj klienta");
        System.out.println("2. Dodaj wydarzenie");
        System.out.println("3. Zarezerwuj bilety");
        System.out.println("4. Anuluj rezerwację");
        System.out.println("5. Pokaż wydarzenia z wolnymi miejscami");
        System.out.println("6. Pokaż wszystkie wydarzenia");
        System.out.println("7. Pokaż klientów");
        System.out.println("8. Pokaż aktywne rezerwacje");
        System.out.println("9. Pokaż wszystkie rezerwacje");
        System.out.println("0. Wyjście");
    }

    private static void handleRegisterCustomer(Scanner scanner, BookingService service) {
        System.out.print("ID klienta: ");
        String id = scanner.nextLine();
        System.out.print("Imię i nazwisko: ");
        String fullName = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        service.registerCustomer(id, fullName, email);
    }

    private static void handleAddEvent(Scanner scanner, BookingService service) {
        System.out.print("ID wydarzenia: ");
        String id = scanner.nextLine();
        System.out.print("Tytuł wydarzenia: ");
        String title = scanner.nextLine();
        LocalDate eventDate = readDate(scanner, "Data wydarzenia (RRRR-MM-DD): ");
        double ticketPrice = readDouble(scanner, "Cena biletu (np. 49.90): ");
        int totalSeats = readInt(scanner, "Liczba miejsc: ");

        service.addEvent(id, title, eventDate, ticketPrice, totalSeats);
    }

    private static void handleReserveTickets(Scanner scanner, BookingService service) {
        System.out.print("ID rezerwacji: ");
        String reservationId = scanner.nextLine();
        System.out.print("ID klienta: ");
        String customerId = scanner.nextLine();
        System.out.print("ID wydarzenia: ");
        String eventId = scanner.nextLine();
        int seatCount = readInt(scanner, "Liczba biletów: ");

        service.reserveTickets(reservationId, customerId, eventId, seatCount);
    }

    private static void handleCancelReservation(Scanner scanner, BookingService service) {
        System.out.print("ID rezerwacji do anulowania: ");
        String reservationId = scanner.nextLine();

        service.cancelReservation(reservationId);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Błąd: wpisz poprawną liczbę całkowitą.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Błąd: wpisz poprawną liczbę (np. 49.90).");
            }
        }
    }

    private static LocalDate readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Błąd: wpisz datę w formacie RRRR-MM-DD (np. 2026-12-20).");
            }
        }
    }
}
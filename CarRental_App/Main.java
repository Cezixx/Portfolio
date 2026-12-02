import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RentalService service = new RentalService();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Wybierz opcję: ");

            switch (choice) {
                case 1 -> handleRegisterCustomer(scanner, service);
                case 2 -> handleAddEquipment(scanner, service);
                case 3 -> handleRentEquipment(scanner, service);
                case 4 -> handleReturnEquipment(scanner, service);
                case 5 -> service.printAvailableEquipment(true);
                case 6 -> service.printAvailableEquipment(false);
                case 7 -> service.printCustomers();
                case 8 -> service.printActiveRentals(true);
                case 9 -> service.printActiveRentals(false);
                case 0 -> {
                    running = false;
                    System.out.println("Zamykanie programu. Do zobaczenia!");
                }
                default -> System.out.println("Nieznana opcja menu. Spróbuj ponownie.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== SYSTEM WYPOŻYCZALNI ===");
        System.out.println("1. Zarejestruj klienta");
        System.out.println("2. Dodaj sprzęt");
        System.out.println("3. Wypożycz sprzęt");
        System.out.println("4. Zwróć sprzęt");
        System.out.println("5. Pokaż dostępny sprzęt");
        System.out.println("6. Pokaż cały sprzęt");
        System.out.println("7. Pokaż klientów");
        System.out.println("8. Pokaż aktywne wypożyczenia");
        System.out.println("9. Pokaż historię wypożyczeń");
        System.out.println("0. Wyjście");
    }

    private static void handleRegisterCustomer(Scanner scanner, RentalService service) {
        System.out.print("ID klienta: ");
        String id = scanner.nextLine();
        System.out.print("Imię i nazwisko: ");
        String fullName = scanner.nextLine();
        System.out.print("Numer dokumentu: ");
        String docNumber = scanner.nextLine();

        service.registerCustomer(id, fullName, docNumber);
    }

    private static void handleAddEquipment(Scanner scanner, RentalService service) {
        System.out.print("ID sprzętu: ");
        String id = scanner.nextLine();
        System.out.print("Nazwa sprzętu: ");
        String name = scanner.nextLine();
        System.out.print("Kategoria: ");
        String category = scanner.nextLine();
        double dailyRate = readDouble(scanner, "Stawka dzienna (np. 120.0): ");

        service.addEquipment(id, name, category, dailyRate);
    }

    private static void handleRentEquipment(Scanner scanner, RentalService service) {
        System.out.print("ID wypożyczenia: ");
        String rentalId = scanner.nextLine();
        System.out.print("ID klienta: ");
        String customerId = scanner.nextLine();
        System.out.print("ID sprzętu: ");
        String equipmentId = scanner.nextLine();
        int plannedDays = readInt(scanner, "Planowana liczba dni: ");

        service.rentEquipment(rentalId, equipmentId, customerId, plannedDays);
    }

    private static void handleReturnEquipment(Scanner scanner, RentalService service) {
        System.out.print("ID wypożyczenia: ");
        String rentalId = scanner.nextLine();
        LocalDate returnDate = readDateOrToday(scanner, "Data zwrotu (RRRR-MM-DD, Enter = dzisiaj): ");

        service.returnEquipment(rentalId, returnDate);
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
                System.out.println("Błąd: wpisz poprawną liczbę (np. 99.50).");
            }
        }
    }

    private static LocalDate readDateOrToday(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Błąd: użyj formatu RRRR-MM-DD (np. 2026-12-10) lub zostaw puste dla dzisiejszej daty.");
            }
        }
    }
}
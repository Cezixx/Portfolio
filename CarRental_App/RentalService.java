import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class RentalService {
    private final List<Equipment> equipmentList = new ArrayList<>();
    private final List<Customer> customerList = new ArrayList<>();
    private final List<Rental> rentalList = new ArrayList<>();


    public void registerCustomer(String id, String fullName, String documentNumber) {
        if (id.isBlank() || fullName.isBlank() || documentNumber.isBlank()) {
            System.out.println("Błąd: ID, imię, nazwisko oraz numer dokumentu muszą zostać wypełnione.");
            return;
        }

        if (findCustomerByID(id) != null) {
            System.out.println("Klient o ID'" + id + "' już istnieje");
            return;
        }

        customerList.add(new Customer(id, fullName, documentNumber));
        System.out.println("Zarejestrowano klienta: " + fullName.trim() + "(ID : " + id.trim() + " )");
    }

    public void addEquipment(String id, String name, String category, double dailyRate) {
        if(id.isBlank() || name.isBlank() || category.isBlank()) {
            System.out.println("Błąd: ID, nazwa oraz kategoria sprzętu są wymagane.");
            return;
        }
        if (dailyRate <=0) {
            System.out.println("Błąd: stawka dzienna musi być większa od zera.");
            return;
        }
        if (findEquipmentByID(id) != null) {
            System.out.println("Błąd: sprzęt o ID '" + id + "' już istnieje.");
            return;
        }

        equipmentList.add(new Equipment(id.trim(), name.trim(), category.trim(), dailyRate, true));
        System.out.println("Dodano sprzęt: " + name.trim() + " (ID: " + id.trim() + ")");
    }

    public Customer findCustomerByID(String id) {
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

    public Equipment findEquipmentByID(String id) {
        if (id == null) {
            return null;
        }
        for (Equipment equipment : equipmentList) {
            if (equipment.getId().equalsIgnoreCase(id.trim())) {
                return  equipment;
            }   
        }
        return null;
    }

    public Rental findRentalByID(String id) {
        if (id == null) {
            return null;
        }
        for (Rental rental : rentalList) {
            if (rental.getId().equalsIgnoreCase(id.trim())) {
                return  rental;
            }   
        }
        return null;
    }

    public boolean isBlank(String value) {
        return value == null || value.isBlank();
    }


    public void rentEquipment(String rentalId, String equipmentId, String customerId, int plannedDays) {
        if (rentalId.isBlank()) {
            System.out.println("Błąd: ID wypożyczenia jest wymagane.");
            return;
        }

        if(findRentalByID(rentalId) != null) {
            System.out.println("Błąd: wypożyczenie o ID '" + rentalId.trim() + "' już istnieje.");
            return;
        }

        if (plannedDays <=0) {
            System.out.println("Błąd: planowana liczba dni musi być większa od zera.");
            return;
        }

        Customer customer = findCustomerByID(customerId);
        if (customer == null) {
            System.out.println("Błąd: nie znaleziono klienta o ID '" + customerId + "'.");
            return;
        }

        Equipment equipment = findEquipmentByID(equipmentId);
        if (equipment == null) {
            System.out.println("Błąd: nie znaleziono klienta o ID '" + equipmentId + "'.");
            return;
        }

        if (!equipment.getAvailable()) {
            System.out.println("Błąd: nie znaleziono sprzętu o ID '" + equipmentId + "'.");
            return;
        }

        LocalDate startDate = LocalDate.now();
        equipment.isAvailable(false);

        Rental rental = new Rental(
            rentalId.trim(),
            equipment,
            customer,
            startDate,
            plannedDays,
            null,
            0.0,
            true
);
        rentalList.add(rental);

        System.out.printf("Wypożyczono '%s' dla klienta %s na %d dni (ID wypożyczenia: %s).%n",
            equipment.getName(),
            customer.getFullName(),
            plannedDays,
            rental.getId()
        );
    }

    public void returnEquipment(String rentalId, LocalDate returnDate) {
        Rental rental = findRentalByID(rentalId);
        if (rental == null) {
            System.out.println("Błąd: nie znaleziono wypożyczenia o ID '" + rentalId + "'.");
            return;
        }

        if (!rental.getActive()) {
            System.out.println("Błąd: to wypożyczenie zostało już zakończone.");
            return;
        }

        LocalDate actualReturnDate = (returnDate != null) ? returnDate : LocalDate.now();
        if (actualReturnDate.isBefore(rental.getStartDate())) {
            System.out.println("Błąd: data zwrotu nie może być wcześniejsza niż data rozpoczęcia (" + rental.getStartDate() + ").");
            return;
        }

        Equipment equipment = rental.getEquipment();
        double dailyRate = equipment.getDailyRate();
        int plannedDays = rental.getPlannedDays();

        double baseCost = plannedDays * dailyRate;
        LocalDate dueDate = rental.getStartDate().plusDays(plannedDays);

        long lateDays = 0;
        double lateFee = 0.0;

        if (actualReturnDate.isAfter(dueDate)) {
            lateDays = ChronoUnit.DAYS.between(dueDate, actualReturnDate);
            lateFee = lateDays * dailyRate;    
        }

        double totalCost = baseCost + lateFee;

        rental.setReturnDate(actualReturnDate);
        rental.setTotalCost(totalCost);
        rental.setActive(false);
        equipment.isAvailable(true);

        System.out.printf("Zwrócono '%s' (%s). Dni spóźnienia: %d | Koszt łączny: %.2f zł%n",
            equipment.getName(),
            actualReturnDate,
            lateDays,
            totalCost);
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

    public void printAvailableEquipment(boolean onlyAvailable) {
        System.out.println(onlyAvailable ? "=== DOSTĘPNY SPRZĘT ===" : "=== WSZYSTKI SPRZĘT ===");
        boolean found = false;
        for (Equipment equipment : equipmentList) {
            if (!onlyAvailable || equipment.getAvailable()) {
                System.out.println(equipment);
                found = true;
            }
        }
        if (!found) {
            System.out.println(onlyAvailable
                ? "Brak dostępnego sprzętu."
                : "Brak sprzętu w systemie");
        }
    }


    public void printActiveRentals(boolean onlyActive) {
        System.out.println(onlyActive ? "=== AKTYWNE WYPOŻYCZENIA ===" : "=== HISTORIA WYPOŻYCZEŃ ===");
        boolean found = false;
        for (Rental rental : rentalList) {
            if (!onlyActive || rental.getActive()) {
                System.out.println(rental);
                found = true;
            }
        }
        if (!found) {
        System.out.println(onlyActive
                ? "Brak aktywnych wypożyczeń."
                : "Brak wypożyczeń w historii.");
    }
    }

    public void printAllRentals() {

    }

}

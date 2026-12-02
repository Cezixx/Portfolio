import java.time.LocalDate;

public class Rental {
    private final String id;
    private final Equipment equipment;
    private final Customer customer;
    private final LocalDate startDate;
    private final int plannedDays;
    private LocalDate returnDate;
    private double totalCost;
    private boolean active;

    public Rental(String id, Equipment equipment, Customer customer, LocalDate startDate, int plannedDays, Object object, double d, boolean b) {
        this.id = id;
        this.equipment = equipment;
        this.customer = customer;
        this.startDate = startDate;
        this.plannedDays = plannedDays;
        this.returnDate = null;
        this.totalCost = 0.00;
        this.active = true;
    }

    public String getId() {
        return this.id;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    public int getPlannedDays() {
        return this.plannedDays;
    }

    public LocalDate getReturnDate() {
        return this.returnDate;
    }

    public double getTotalCost() {
        return this.totalCost;
    }

    public boolean getActive() {
        return this.active;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String status = this.active ? "AKTYWNE" : "ZAKOŃCZONE";
        String equipmentName = this.equipment != null ? this.equipment.getName() : "brak";
        String customerName = this.customer != null ? this.customer.getFullName() : "brak";
        String returnInfo = this.returnDate != null ? this.returnDate.toString() : "brak";

        return String.format(
                "Wypożyczenie [ID: %s] [%s] | Sprzęt: %s | Klient: %s | Start: %s (dni: %d) | Zwrot: %s | Koszt: %.2f zł",
                this.id,
                status,
                equipmentName,
                customerName,
                this.startDate,
                this.plannedDays,
                returnInfo,
                this.totalCost
        );
    }
}

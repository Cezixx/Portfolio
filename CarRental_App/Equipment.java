public class Equipment {
    private final String id;
    private String name;
    private String category;
    private double dailyRate;
    private boolean available;

    public Equipment(String id, String name, String category, double dailyRate, boolean available) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public double getDailyRate() {
        return this.dailyRate;
    }

    public boolean getAvailable() {
        return this.available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDailyRate(double dailyRate) {
        if (dailyRate <= 0) {
            System.out.println("Stawka dzienna musi być większa od zera.");
            return;
        }
        this.dailyRate = dailyRate;
    }

    public void isAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = this.available ? "Dostępny" : "Wypożyczony";
        return  String.format(
            "Sprzęt [ID: %s] %s (%s) | Stawka: %.2f zł/dzień | %s",
            this.id,
            this.name,
            this.category,
            this.dailyRate,
            status
        );
    }   
}

public class Doctor {
    private final String id;
    private String name;
    private String lastName;
    private String specialty;

    public Doctor(String id, String name, String lastName, String specialty) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Pole ID nie może być puste.");
        }
        this.id = id.trim();

        setName(name);
        setLastName(lastName);
        setSpecialty(specialty);
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pole name nie może być puste.");
        }
        this.name = name.trim();
    }

    public String setLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Pole lastName nie może być puste.");
        }
        this.lastName = lastName.trim();
    }
    
    public String getSpecialty() {

        return this.specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty.trim();
    }

    @Override
    public String toString() {
        String specialtyLabel = (this.specialty == null || this.specialty.isBlank())
                ? "lekarz ogólny"
                : this.specialty;

        return String.format(
                "Doktor [ID: %s] %s %s | Specjalizacja: %s",
                this.id,
                this.name,
                this.lastName,
                specialtyLabel
        );
    }

}
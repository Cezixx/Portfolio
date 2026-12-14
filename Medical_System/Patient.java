public class Patient {
    private final String id;
    private String name;
    private String lastName;
    private String personalNumber;

    public Patient(String id, String name, String lastName, String personalNumber) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Pole ID nie może być puste.");
        }
        this.id = id.trim();


        setName(name);
        setLastName(lastName);
        setPersonalNumber(personalNumber);
    }


    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getPersonalNumber() {
        return this.personalNumber;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pole name nie może być puste.");
        }
        this.name = name.trim();
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Pole lastName nie może być puste");
        }
        this.lastName = lastName.trim();
    }

    public void setPersonalNumber(String personalNumber) {
        if (personalNumber == null || personalNumber.isBlank()) {
            throw new IllegalArgumentException("Pole personalNumber nie może być puste.");
        }
        this.personalNumber = personalNumber.trim();
    }

    @Override
    public String toString() {
        return String.format(
                "Pacjent [ID: %s] %s | Imię: %s | Nazwisko: %s | Pesel: %s",
                this.id,
                this.name,
                this.lastName,
                this.personalNumber
        );
    }
}

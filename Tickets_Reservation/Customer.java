public class Customer {
    private final String id;
    private String fullName;
    private String email;

    public Customer(String id, String fullName, String email) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();
        setFullName(fullName);
        setEmail(email);
    }

    public String getId() {
        return this.id;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Imię i nazwisko klienta nie może być puste.");
        }
        this.fullName = fullName.trim();
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Podaj poprawny adres e-mail klienta.");
        }
        this.email = email.trim();
    }

    @Override
    public String toString() {
        return String.format(
                "Klient [ID: %s] %s | E-mail: %s",
                this.id,
                this.fullName,
                this.email
        );
    }

}

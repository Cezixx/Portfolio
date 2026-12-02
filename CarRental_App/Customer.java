public class Customer {
    private final String id;
    private String fullName;
    private String documentNumber;

    public Customer(String id, String fullName, String documentNumber) {
        this.id = id;
        this.fullName = fullName;
        this.documentNumber = documentNumber;
    }

    public String getId() {
        return this.id;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getDocumentNumber() {
        return this.documentNumber;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            System.out.println("To pole nie może być puste.");
            return;
        }
        this.fullName = fullName;
    }

    public void setDocumentNumber(String documentNumber) {
        if (documentNumber == null || documentNumber.isBlank()) {
            System.out.println("To pole nie może być puste.");
            return;
        }
        this.documentNumber = documentNumber;
    }

    @Override
    public String toString() {
        return String.format(
            "Klient [ID: %s] %s | Dokument: %s",
            this.id,
            this.fullName,
            this.documentNumber
        );
    }
}

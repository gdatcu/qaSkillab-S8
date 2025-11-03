public class RezultatTest {
    private String testId;
    private StatusTest status; // Câmpul este de tipul nostru nou, enum!

    public RezultatTest(String testId, StatusTest status) {
        this.testId = testId;
        this.status = status;
    }

    public StatusTest getStatus() {
        return this.status;
    }
}
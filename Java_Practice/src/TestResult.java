enum Status {
    PASS, FAIL, SKIP
}

public class TestResult {

    String testName;
    Status status;

    public TestResult(String testName, Status status) {
        this.testName = testName;
        this.status = status;

    }

    public Status getStatus() {
        return status;
    }

}

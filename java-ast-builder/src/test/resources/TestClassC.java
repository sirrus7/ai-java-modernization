public class TestClassC {
    
    private TestClassB testClassB;

    public TestClassC() {
        this.testClassB = new TestClassB();
    }

    public void execute() {
        testClassB.callMyMethod();
    }
}

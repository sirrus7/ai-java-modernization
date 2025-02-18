public class TestClassB {
    
    private TestClass testClass;

    public TestClassB() {
        this.testClass = new TestClass();
    }

    public void callMyMethod() {
        testClass.myMethod(10);
    }

    public int computeValue(int a, int b) {
        return testClass.computeSum(a, b);
    }
}

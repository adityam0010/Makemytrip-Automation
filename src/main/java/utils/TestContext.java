package utils;

public class TestContext {
    private static ThreadLocal<String> module = ThreadLocal.withInitial(() -> "Flights");

    public static String getModule() {
        return module.get();
    }

    public static void setModule(String context) {
        module.set(context);
    }
}
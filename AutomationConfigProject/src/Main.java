public class Main {
    public static void main(String[] args) {
        ConfigurationManager c1 = ConfigurationManager.getInstance();
        ConfigurationManager c2 = ConfigurationManager.getInstance();
        System.out.println("Same instance: " + (c1 == c2));

        String browser = c1.getProperty("browser");
        String url = c1.getProperty("url");
        int timeout = Integer.parseInt(c1.getProperty("timeout"));
        boolean headless = Boolean.parseBoolean(c1.getProperty("headless"));

        TestConfig test1 = new TestConfig.Builder()
            .setBrowser(browser).setUrl(url).setTimeout(timeout)
            .setHeadless(headless).build();

        TestConfig test2 = new TestConfig.Builder()
            .setBrowser("firefox").setUrl(url).setTimeout(20)
            .setHeadless(true).build();

        System.out.println("\nTest Configuration 1:");
        System.out.println(test1);
        System.out.println("\nTest Configuration 2:");
        System.out.println(test2);
        System.out.println("\nSame TestConfig object: " + (test1 == test2));
    }
}

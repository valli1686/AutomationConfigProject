public class TestConfig {
    private final String browser;
    private final String url;
    private final int timeout;
    private final boolean headless;

    private TestConfig(Builder builder) {
        this.browser = builder.browser;
        this.url = builder.url;
        this.timeout = builder.timeout;
        this.headless = builder.headless;
    }

    public static class Builder {
        private String browser;
        private String url;
        private int timeout;
        private boolean headless;

        public Builder setBrowser(String browser) {
            this.browser = browser;
            return this;
        }
        public Builder setUrl(String url) {
            this.url = url;
            return this;
        }
        public Builder setTimeout(int timeout) {
            this.timeout = timeout;
            return this;
        }
        public Builder setHeadless(boolean headless) {
            this.headless = headless;
            return this;
        }
        public TestConfig build() {
            return new TestConfig(this);
        }
    }

    @Override
    public String toString() {
        return "Browser: " + browser + "\nURL: " + url
            + "\nTimeout: " + timeout + "\nHeadless: " + headless;
    }
}

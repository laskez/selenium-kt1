import org.junit.jupiter.api.Test;

public class GoogleTest extends BrowserFixture {

    @Test
    public void testGoogleTitle() throws InterruptedException {
        driver.get("https://www.google.com");
        Thread.sleep(20000);

        String title = driver.getTitle();
        System.out.println(title);

        assert title.contains("Google");
    }
}
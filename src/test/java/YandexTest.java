import org.junit.jupiter.api.Test;

public class YandexTest extends BrowserFixture {

    @Test
    public void testYandexTitle() throws InterruptedException {
        driver.get("https://ya.ru");

        String title = driver.getTitle();
        System.out.println(title);

        assert title.contains("Яндекс");
    }
}
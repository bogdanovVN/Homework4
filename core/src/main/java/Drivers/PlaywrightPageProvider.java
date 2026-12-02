package Drivers;

import com.microsoft.playwright.*;
import io.cucumber.spring.ScenarioScope;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@ScenarioScope
public class PlaywrightPageProvider {

    @Value("${ui.headless}")
    private boolean isHeadless;

    private Playwright playwright;
    private Browser browser;
    private Page page;

    public Page getPage() {
        if (page == null) {
            initBrowser();
        }
        return page;
    }

    private void initBrowser() {
        playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-test");

        browser = launchBrowser(playwright);

        page = browser.newPage();
    }

    private Browser launchBrowser(Playwright playwright) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(isHeadless)
                .setTimeout(30000));
    }

    @PreDestroy
    public void close() {
        if (browser != null && browser.isConnected()) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}

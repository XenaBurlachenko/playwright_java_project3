package config;

import com.microsoft.playwright.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class PlaywrightConfig {
    
    @Bean
    @Scope("prototype")
    public Playwright playwright() {
        return Playwright.create();
    }
    
    @Bean
    @Scope("prototype")
    public Browser browser(Playwright playwright) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }
    
    @Bean
    @Scope("prototype")
    public Page page(Browser browser) {
        return browser.newPage();
    }
}

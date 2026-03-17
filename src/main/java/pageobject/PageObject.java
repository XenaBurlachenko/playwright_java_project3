package pageobject;

import com.microsoft.playwright.Page;
import locators.Locators;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PageObject {
    
    @Autowired
    private Page page;
    
    @Autowired
    private Locators locators;
    
    public void open(String url) {
        page.navigate(url);
    }
    
    public String getHeaderText() {
        return page.locator(locators.h1Header).textContent();
    }
    
    public void closeBrowser() {
        if (page != null && page.context() != null && page.context().browser() != null) {
            page.context().browser().close();
        }
    }
}

package test;

import config.PlaywrightConfig;
import config.SpringConfig;
import pageobject.PageObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

@ContextConfiguration(classes = {SpringConfig.class, PlaywrightConfig.class, PageObject.class})
public class H1Test extends AbstractTestNGSpringContextTests {
    
    @Autowired
    private PageObject pageObject;
    
    @Test
    public void testH1Header() {
        try {
            pageObject.open("https://algosstile.github.io/vue-app/index.html");
            String headerText = pageObject.getHeaderText();
            assertTrue(headerText.contains("Каталог"), 
                      "H1 заголовок должен содержать слово 'Каталог'");
        } finally {
            pageObject.closeBrowser();
        }
    }
}

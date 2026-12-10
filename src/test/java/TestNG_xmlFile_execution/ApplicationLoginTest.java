package TestNG_xmlFile_execution;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ApplicationLoginTest {

Playwright playwright;
Browser browser;
BrowserContext browsercontext;
Page page;



@BeforeMethod

public void demoTest() 
{
	playwright = Playwright.create();
	browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	browsercontext = browser.newContext();
	page = browsercontext.newPage();
	page.navigate("https://eventhub.rahulshettyacademy.com/");
	page.locator("#email").fill("Sivanaveen567@gmail.com");
	page.locator("#password").fill("Chennai@29");
	page.locator("#login-btn").click();

}

@Test

public void eventTest()
{
	
page.locator("#nav-events").click();
assertThat(page.locator("h1").nth(0)).hasText("Upcoming Events");
System.out.println("visible text verified");

assertThat(page).hasTitle("EventHub — Discover & Book Events");
System.out.println("Title verified:"+page.title());
	
}

}
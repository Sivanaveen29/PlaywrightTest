package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class login_page  {
	
	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;
	
	Properties prop;
	FileInputStream file;	
	String url;
	
	private static final String UserId = "#email";
	private static final String Pswd = "#password";
	private static final String Loginbutton ="#login-btn";
	
public login_page(Page page , String URL)
{
	this.page = page ;
	this.url = URL;
}
	
public void properties() throws IOException
{
	prop = new Properties();
	file = new FileInputStream("./Files/PropertiesConfiguration.properties");
	prop.load(file);
	url = prop.getProperty("RahulEvents");
}


public Dashboard_page loginapp() 

{	
	playwright = Playwright.create();
	browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
	browsercontext = browser.newContext();
	page = browsercontext.newPage();
	page.navigate(url);
	page.locator(UserId).fill("sivanaveen567@gmail.com");
	page.locator(Pswd).fill("Chennai@29");
	page.locator(Loginbutton).click();
	page.waitForTimeout(3000);
	return new Dashboard_page(page);
	
}
	

}

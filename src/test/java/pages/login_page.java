package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import com.microsoft.playwright.Page;


public class login_page  {
	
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
	file = new FileInputStream("./Properties files/PropertiesConfiguration.properties");
	prop.load(file);
	url = prop.getProperty("RahulEvents");
}



public Dashboard_page loginapp() 
  {	
	page.navigate(url);
	page.locator(UserId).fill("sivanaveen567@gmail.com");
	page.locator(Pswd).fill("Chennai@29");
	page.locator(Loginbutton).click();
	page.waitForTimeout(3000);
	return new Dashboard_page(page);
	
}


}

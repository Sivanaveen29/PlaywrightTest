package TestNG_xmlFile_execution;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Locator.GetByRoleOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Event_Ticket_Booking {
		Playwright playwright;
		Browser browser;
		BrowserContext browsercontext;
		Page page;
		
@BeforeMethod
	public void demoTest() {

		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		browsercontext = browser.newContext();
		page = browsercontext.newPage();
		page.navigate("https://eventhub.rahulshettyacademy.com/");
		page.locator("#email").fill("sivanaveen567@gmail.com");
		page.locator("#password").fill("Chennai@29");
		page.locator("#login-btn").click();
			
		}
	
	
@Test
	public void BookingTickets() {
		
		page.locator("//div[@class='hidden md:flex items-center gap-1']//a[text()='Events']").click();
		Locator events = page.locator("#event-card");
		Locator SivaEvent = events.filter(new Locator.FilterOptions().setHasText("Automation Playwright Course"));
		String BeforeSeatcount  = SivaEvent.getByText("seats").innerText();
		System.out.println("Available Seats:"+BeforeSeatcount);
		
		int Beforeintegercount = Integer.parseInt(BeforeSeatcount.split(" ")[0]);
		System.out.println(Beforeintegercount);
		
		
		SivaEvent.getByRole(AriaRole.LINK, new GetByRoleOptions().setName("Book now")).click();	
		page.waitForTimeout(3000);
		
		assertThat(page.getByText("Book Tickets")).isVisible();
		
		Locator ticket = page.locator("div[class='lg:col-span-1']");
		
		ticket.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("+")).click();
		page.waitForTimeout(3000);
		ticket.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("+")).click();
		
		ticket.locator("#customerName").fill("Joseph");
		ticket.locator("#customer-email").fill("Siva@gmail.com");
		ticket.locator("#phone").fill("9856265420");
		ticket.locator("#confirm-booking").click();
		assertThat(page.getByText("Booking Confirmed")).isVisible();
		System.out.println("Ticket booking confirmation message Received");
		
		String Bookingid1 =page.locator("//span[@class='booking-ref font-mono font-bold text-indigo-600']").innerText();
		
		System.out.println("Booking id:"+Bookingid1);

		//verify booking id in booking section
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();
		
		assertThat(page.getByText(Bookingid1)).isVisible();
		
		System.out.println("Successfully booking id founded in booking sections");
		
		page.waitForTimeout(5000);
		
		
		
		
	}


}

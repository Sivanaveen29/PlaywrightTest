package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class CreateEvent_Page {

Page page ;

private static final String TitleName ="#event-title-input";
private static final String Categoryoption = "#category" ;
private static final String City = "#city" ;
private static final String VanueName = "#venue";
private static final String DateandTime = "//div[@class='flex flex-col gap-1 ']//input";
private static final String PriceAmount = "//div[@class='flex flex-col gap-1 ']//input";
private static final String Totalseats = "//div[@class='flex flex-col gap-1 ']//input";

public CreateEvent_Page(Page page)
{
	this.page =page;
}
	

public BookEvent_Page CreateEvent(String EventTitle, String EventCategory,String CityDetails,String Venue,
		String DateandTimeDetail, String Price , String Seats)
{
	page.locator("#nav-events").click();
	page.getByRole(AriaRole.BUTTON, 
			new Page.GetByRoleOptions().setName("Add New Event")).click();
	
	
	page.locator(TitleName).fill(EventTitle);
	
	Locator Category = page.locator(Categoryoption);
	Category.selectOption(new SelectOption().setLabel(EventCategory));
	page.locator(City).fill(CityDetails);
	page.locator(VanueName).fill(Venue);
	page.locator(DateandTime).nth(1).fill(DateandTimeDetail);
	page.locator(PriceAmount).nth(2).fill(Price);
	page.locator(Totalseats).nth(3).fill(Seats);
	page.locator("button[type=submit]").click();
	page.waitForTimeout(5000);
	assertThat(page.getByText("Event Created")).isVisible();
	System.out.println("Successfully message Popup Received - Event has been created ");
	
	page.waitForTimeout(5000);
	
	return new BookEvent_Page(page);
}

}

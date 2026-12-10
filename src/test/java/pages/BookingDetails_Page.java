package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator.GetByRoleOptions;
import com.microsoft.playwright.options.AriaRole;

public class BookingDetails_Page {
	
Page page;
	
private static final String NameLocator = "#customerName";
private static final String EmailLocator = "#customer-email";
private static final String PhoneLocator = "#phone";
private static final String BookButton = "#confirm-booking";

public BookingDetails_Page(Page page)
{

	this.page = page ;
}


public void FillDetails(String name, String Email, String phone)
{
	Locator ticket = page.locator("div[class='lg:col-span-1']");
	ticket.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("+")).click();
	page.waitForTimeout(3000);
	
	ticket.locator(NameLocator).fill(name);
	ticket.locator(EmailLocator).fill(Email);
	ticket.locator(PhoneLocator).fill(phone);
	ticket.locator(BookButton).click();
	
	assertThat(page.getByText("Booking Confirmed")).isVisible();
	System.out.println("Ticket booking confirmation message Received");
	
}

public void VerifyBooking()
{
	String Bookingid1 =page.locator("//span[@class='booking-ref font-mono font-bold text-indigo-600']").innerText();
	System.out.println("Booking id:"+Bookingid1);
	page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();
	assertThat(page.getByText(Bookingid1)).isVisible();
	System.out.println("Successfully booking id founded in booking sections");
	
}






}
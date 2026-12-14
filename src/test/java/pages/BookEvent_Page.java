package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator.GetByRoleOptions;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.HashMap;

public class BookEvent_Page {

Page page ;

public BookEvent_Page(Page page) 
{
	this.page = page ;
}	

public void GotoEvent()
{
	page.locator("#nav-events").click();
	
	
}


public Locator GetEvent(HashMap <String,String> data)
{
	Locator event = page.locator("#event-card");
	assertThat(event.first()).isVisible();
	Locator RSEvent = event.filter(new Locator.FilterOptions().setHasText(data.get("EventTitle")));
	return RSEvent;
}

/*--> give return object value inside bracket then only 
we have to use locator object current method */ 

public Locator SeatAvailable(Locator RSEvent) 
{
  String SeatText =RSEvent.getByText("seatsir").innerText();
  System.out.println(SeatText);
  int seatcount = Integer.parseInt(SeatText.split(" ")[0]);
  System.out.println(seatcount);
  return RSEvent;
}

public BookingDetails_Page BookEvent(Locator RSEvent)
{
	RSEvent.getByRole(AriaRole.LINK, new GetByRoleOptions().setName("Book now")).click();	
	page.waitForTimeout(3000);
	return new BookingDetails_Page(page);

	
}






}

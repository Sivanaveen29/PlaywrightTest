package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.Page;

public class Dashboard_page{
	
Page page;

public Dashboard_page(Page page) //constructor
{
	this.page = page;
}
	
	
public CreateEvent_Page dashboard()
{
	assertThat(page).hasTitle("EventHub — Discover & Book Events");
	System.out.println("page title verified");
	page.waitForTimeout(3000);
	
	return new CreateEvent_Page(page);
}




}

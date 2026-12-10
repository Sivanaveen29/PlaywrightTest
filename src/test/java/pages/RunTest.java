package pages;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import utility.DataProvider_Utility;

public class RunTest {
	
Page page;
String url ;

@DataProvider(name = "EventCreateData")

public Object[][] TestData() throws IOException
	{
	
		return DataProvider_Utility.SetupData("./mvn-Json/EventCreate.json");
		
	}
	
@Test (dataProvider = "EventCreateData",testName = "smoke1")

public void run(HashMap<String,String> data) throws IOException 
{
	login_page LP = new login_page(page, url);
	LP.properties();
	Dashboard_page DB = LP.loginapp();
	// next class file name   objectName = currentobject.methodname();
	CreateEvent_Page CE = DB.dashboard();
	BookEvent_Page BE = CE.CreateEvent(
			data.get("EventTitle"),
			data.get("Category"),
			data.get("City"),
			data.get("PLace"),
			data.get("EventDateAndTime"),
			data.get("Price"),
			data.get("TotalSeats"));
	BE.GotoEvent();
	Locator RSEvent = BE.GetEvent(data);
	BE.SeatAvailable(RSEvent); //--> inside bracket return value object
	BookingDetails_Page BD = BE.BookEvent(RSEvent);
	BD.FillDetails(data.get("FullName"),data.get("Email"),data.get("Phone"));
	BD.VerifyBooking();
	
	
}

}

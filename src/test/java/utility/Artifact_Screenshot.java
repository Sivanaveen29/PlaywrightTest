package utility;

import java.nio.file.Path;

import com.microsoft.playwright.Page;

public class Artifact_Screenshot {
	

public static void screenshot(Page page, String SPathName )
{

	try {
		 page.screenshot(new Page.ScreenshotOptions().
				 setPath(Path.of(SPathName)).setFullPage(true));

		Allure_Util.attachScreenshot(SPathName);

		System.out.println("Screenshot captured");

	} catch (Exception e) {
		System.out.println("Unable to Screenshot files");
		e.printStackTrace();
}

}

}

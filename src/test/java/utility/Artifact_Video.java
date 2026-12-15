package utility;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;

public class Artifact_Video {

	
public static void video(Page page, BrowserContext browsercontext, String VPathName) throws IOException
{
	Path oldPath = page.video().path();
	
	browsercontext.close();
	
	Files.move(oldPath, Path.of(VPathName), StandardCopyOption.REPLACE_EXISTING);

	Allure_Util.attachVideo(VPathName);

	System.out.println("Video attached");
}
}

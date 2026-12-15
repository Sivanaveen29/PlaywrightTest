package utility;

import java.nio.file.Path;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Tracing;

public class Artifact_Trace {
	
	
public static void TraceViewer(BrowserContext browsercontext, String TPathname)
{
	
	 try {
         browsercontext.tracing().stop(new Tracing.StopOptions()
 				.setPath(Path.of(TPathname)));

     } catch (Exception e) {
     	System.out.println("Unable to save trace files");
         e.printStackTrace();
     }
}

}

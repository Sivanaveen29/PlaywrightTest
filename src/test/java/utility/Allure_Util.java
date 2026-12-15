package utility;

import java.io.FileInputStream;

import io.qameta.allure.Allure;

public class Allure_Util {
	
public static void attachScreenshot(String path)
	{
		try {
            Allure.addAttachment("Failure Screenshot",new FileInputStream(path));
        }
        catch(Exception e) {
            e.printStackTrace();
        }
	}


public static void attachTrace(String path) {
    try {
        Allure.addAttachment("Trace Viewer","application/zip",new FileInputStream(path),".zip");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
		
public static void attachVideo(String path)
	{
	  try {
		   Allure.addAttachment("Execution Video","video/webm",new FileInputStream(path),".webm");
		   }
		 catch(Exception e) {
		    e.printStackTrace();
		   }
}
	
}

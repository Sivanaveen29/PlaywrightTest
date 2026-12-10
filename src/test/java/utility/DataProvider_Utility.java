package utility;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import com.google.gson.reflect.TypeToken;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;

public class DataProvider_Utility {
	

	
@DataProvider

public static Object[][] SetupData(String Filepath) throws IOException
 {
	String filedata = new String(Files.readAllBytes(Paths.get(Filepath)));
		
	Type type = new TypeToken<List<HashMap<String,String>>>() {}.getType();
		
	List<HashMap<String,String>> list = new Gson().fromJson(filedata, type);
		
	Object[][] table = new Object[list.size()][1];
	 
	for(int i =0 ; i<list.size(); i++)
	  {
	   table[i][0]=list.get(i);
	   }
	
	return table;
		
	}

}		

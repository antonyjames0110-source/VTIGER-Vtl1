package practice.genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class File_Utility {

	public String getDataFromPropertiesFile(String key) throws IOException {
		
		//changed the file path
		FileInputStream fis = new FileInputStream(
			    "./src/main/resources/commondata.properties"
			);
		Properties pobj = new Properties();
		pobj.load(fis);
		String data = pobj.getProperty(key);
		return data;
		
	}
}

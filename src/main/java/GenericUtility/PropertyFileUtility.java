package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/* This class consists of method to read the data from properties file
 * 
 */
public class PropertyFileUtility {
	/**
	 * This method is used to read the data from property file provided key
	 * @param key
	 * @return 
	 * @throws I
	 */
	public String toreadDataFromPropertyFile(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\CommonTestData.Properties");
		Properties pro=new Properties();
		pro.load(fis);
		String value=pro.getProperty(key);
		return value;
	}

}

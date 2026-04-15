package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GetDataFromPropertiesFile {
	public static void main(String [] args) throws IOException {
		//File
	   //FileReader
	  //FileInputStream 
		
		
		// Step 1:> create a java Representation Object of the physical file
		FileInputStream fis = new FileInputStream("./src/test/resources/cd.properties");
		
		
		//Step 2:> by using load(),load all the keys
		Properties pObj = new Properties();
		pObj.load(fis);
		
		//Step 3:> by using getProperty("key") get the value by passing "key"
		String browser = pObj.getProperty("bro");
		String ur = pObj.getProperty("url");
		String username = pObj.getProperty("un");
		String password = pObj.getProperty("pwd");
		
		System.out.println(browser);
		System.out.println(ur);
		System.out.println(username);
		System.out.println(password);
		
		
		
		
	}

}


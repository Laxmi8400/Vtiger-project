package ddt;
import java.io.FileReader;
import java.io.IOException;


import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class GetDataFromJsonFile{
	public static void main(String[] args) throws IOException, org.json.simple.parser.ParseException {
		
		FileReader fr= new FileReader("./src/test/resources/cd2.json");
		
		JSONParser jp= new JSONParser();
		Object obj =jp.parse(fr); 
		
		JSONObject pObj = (JSONObject)obj;
		
		String browser =pObj.get("bro").toString();
		
		System.out.println(browser);
	}
	
}
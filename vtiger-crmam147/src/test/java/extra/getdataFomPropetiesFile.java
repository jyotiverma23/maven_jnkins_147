package extra;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class getdataFomPropetiesFile {
 public static  void main(String[] args) throws IOException {
	 
	 //step1 => get the jro of the physical file
	 FileInputStream fis = new FileInputStream("./src/main/resources/commondata.properties");
	 //step2 => load all the key by giving they keys in the getProperty(key)
	 Properties pObj = new Properties();
	 pObj.load(fis);
	 //step3 => get the value by giving they keys in the getProperty(key)
	 String BROWSER = pObj.getProperty("bro");
	 String USERNAME = pObj.getProperty("un");
	 String URL = pObj.getProperty("url");
	 String PASSWORD = pObj.getProperty("pwd");
	
	 
	 System.out.println(BROWSER);
	 System.out.println(URL);
	 System.out.println(USERNAME);
	 System.out.println(PASSWORD);
	 
 }
} 

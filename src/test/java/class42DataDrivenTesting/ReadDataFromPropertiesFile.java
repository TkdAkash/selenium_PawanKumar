package class42DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadDataFromPropertiesFile {
	
	public static void main(String args[]) throws IOException {
		
		Properties pObj = new Properties();
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testData\\config.properties");
		
		pObj.load(file);
		
		System.out.println(pObj.getProperty("appURL"));
		
//		print keys
//		Set<String> keys = pObj.stringPropertyNames();
//		for(String k: keys) {
//			System.out.println(k);
//		}
		
//		Set<Object> keysObj= pObj.keySet();
//		for(Object o:keysObj) {
//			System.out.println(o);
//		}
		
		
//		printvalues
		 Collection<Object> values = pObj.values();
		 System.out.println(values);
		 
		 file.close();
	}

}

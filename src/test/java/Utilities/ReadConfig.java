package Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class ReadConfig {
	
	Properties properties;
	
	String path = "config.properties";
	
	
	public ReadConfig(){
		
		properties = new Properties();
		
		FileInputStream file;
		try {
			
			file = new FileInputStream(path);
			properties.load(file);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	public String getBrowser() {
		String browser_value = properties.getProperty("browser");
		return browser_value;
	}
	
	public String getURL() {
		String url = properties.getProperty("url");
		return url;
	}

}

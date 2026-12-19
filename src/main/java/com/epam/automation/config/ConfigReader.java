package com.epam.automation.config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop=new Properties();
	static {
		try {
			FileInputStream fis=new FileInputStream("src/test/resources/config.properties");
			prop.load(fis);
			fis.close();
			}catch(Exception e) {
				
				e.printStackTrace();
			}
	}
	public static String getProperty(String key) {
		return prop.getProperty(key);
	}
}

package com.config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigerReader {

	private static Properties prop = new Properties();

	static {
		try (FileInputStream fis = new FileInputStream("B:\\WorkSpace For Eclipse\\SeleniumJavaFramework\\src\\main\\resources\\config.properties")) {
			prop.load(fis);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String get(String Key) {
		return prop.getProperty(Key);
	}

}

package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static final String CONFIG_FILE_PATH=
			System.getProperty("user.dir")+"/Config/Config.properties";
	
	private static Properties properties;
	
	private ConfigReader() {
		
	}

	private static synchronized void loadproperties() {
		if(properties==null) {
			properties=new Properties();
			try (FileInputStream inputStream= new FileInputStream(CONFIG_FILE_PATH)){
				properties.load(inputStream);
			}catch (IOException e) {
				// TODO: handle exception
				throw new RuntimeException("Unable to load configuration file from : "+ CONFIG_FILE_PATH,e);
			}
		}
	}
	
	public static String getProperty(String key) {
		loadproperties();
		return properties.getProperty(key);
	}
	
	public static String getProperty(String key, String defaultValue) {
		loadproperties();
		return properties.getProperty(key,defaultValue);
	}
}

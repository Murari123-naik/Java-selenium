package Automation.Automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class properties_file {

	public static void main(String[] args) throws IOException {
		Properties prop=new Properties();
		
		FileInputStream file=new FileInputStream("C://Users//murari.n//Downloads//config.properties.txt");
		prop.load(file);
		
		
		String username = prop.getProperty("username");
		String password=prop.getProperty("password");
		String url=prop.getProperty("url");
		
		
		System.out.println(username);
		System.out.println(password);
		System.out.println(url);
	}
}
           
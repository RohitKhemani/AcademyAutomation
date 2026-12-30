package org.base.setup;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserLaunch {
	public static ChromeDriver driver;
	
	public static void initLaunch() throws InterruptedException {
		
		
	
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.indusind.bank.in/in/en/nri.html");
	
	System.out.println("Title of the Page is:" +driver.getTitle());
	
	}
	

}

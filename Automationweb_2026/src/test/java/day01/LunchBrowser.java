package day01;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
	//	driver.get("https://katalon-demo-cura.herokuapp.com/");//way01//
		
		
		
		//way02//
		
	driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");

	}

}

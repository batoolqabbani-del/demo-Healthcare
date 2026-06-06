package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LarnLink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 ChromeDriver driver = new ChromeDriver();
	 
		driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");   
		
	   //way01Get
	       //way01link test 
	      //  driver.findElement(By.linkText("info@katalon.com")).click();
		
		//way02
		driver.findElement(By.partialLinkText("info@katalon")).click();
		
		
		
	}

}

package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LarnDdl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		 
		driver.navigate().to("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");   
		 driver.manage().window().maximize();
		 //laern single DDL
		 
		// WebElement CourseDDL = driver.findElement(By.id("course"));
		// Select dd=new Select(CourseDDL);
		//dd.selectByIndex(1);    //way01
		// dd.selectByValue("java");//way02
	//	dd.selectByVisibleText("java");//way03

		//multi ddl
		 WebElement MultiDDL = driver.findElement(By.id("ide"));
		 Select ide=new Select( MultiDDL);
		 ide.selectByIndex(0);
		 ide.selectByIndex(1);
		 ide.selectByIndex(2);
		 ide.deselectByIndex(2);

		 
		 
		 
		 
		 
	}

}

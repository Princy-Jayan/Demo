package dropdownhandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Blazedemodropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.blazedemo.com/");
		Select DeptCity=new Select(driver.findElement(By.name("fromPort")));
		DeptCity.selectByVisibleText("Boston");
		Select DestCity=new Select(driver.findElement(By.name("toPort")));
		DestCity.selectByVisibleText("New York");
		driver.findElement(By.xpath("//input[@value=\"Find Flights\"]")).click();
		// WebElement Findflights=driver.findElement(By.xpath("//input[@value=\"Find Flights\"]"));
		// Findflights.click();
		driver.close();

	}

}

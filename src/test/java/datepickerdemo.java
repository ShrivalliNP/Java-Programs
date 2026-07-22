import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Month;
import java.util.List;
public class datepickerdemo {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://jqueryui.com/datepicker/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.switchTo().frame(0);
	selectDateNavigation(driver,"2025","August","25");
	}
	public static void selectDateNavigation(WebDriver driver,String year,String month,String date)
	{
		driver.findElement(By.id("datepicker"));
		while(true)
		{
			String currentYear=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			String currentMonth=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
			
			int targetMonthValue=Month.valueOf(month.toUpperCase()).getValue();
			int currentMonthValue=Month.valueOf(currentMonth.toUpperCase()).getValue();
			int targetYear=Integer.parseInt(year);
			int currentYear=Integer.parseInt(currentYear);
		}
	}
	}




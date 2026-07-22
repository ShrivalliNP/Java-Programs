import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Month;
import java.util.List;

public class DatePicker {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();

        driver.switchTo().frame(0);

        selectDateByNavigation(driver, "August", "2027", "15");

        // driver.quit();
    }

    public static void selectDateByNavigation(WebDriver driver,
                                              String targetMonth,
                                              String targetYear,
                                              String targetDate) {

        driver.findElement(By.id("datepicker")).click();

        while (true) {

            String currentMonth = driver.findElement(
                    By.className("ui-datepicker-month")).getText();

            String currentYear = driver.findElement(
                    By.className("ui-datepicker-year")).getText();

            int currentMonthValue = Month.valueOf(currentMonth.toUpperCase()).getValue();
            int targetMonthValue = Month.valueOf(targetMonth.toUpperCase()).getValue();

            int currentYearValue = Integer.parseInt(currentYear);
            int targetYearValue = Integer.parseInt(targetYear);

            if (currentMonth.equalsIgnoreCase(targetMonth)
                    && currentYear.equals(targetYear)) {
                break;
            }

            // Future date → Click Next
            if (targetYearValue > currentYearValue
                    || (targetYearValue == currentYearValue
                    && targetMonthValue > currentMonthValue)) {

                driver.findElement(
                        By.xpath("//a[@data-handler='next']")).click();
            }

            // Past date → Click Previous
            else {

                driver.findElement(
                        By.xpath("//a[@data-handler='prev']")).click();
            }
        }

        List<WebElement> dates = driver.findElements(
                By.xpath("//table[@class='ui-datepicker-calendar']//td/a"));

        for (WebElement dt : dates) {

            if (dt.getText().equals(targetDate)) {
                dt.click();
                break;
            }
        }
    }
}
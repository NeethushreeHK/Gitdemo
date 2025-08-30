package Shoppingcart;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Basewait {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		// we have 2 sec gap after clicking on  proceed btn.

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//if implicit wait is not applied , the entering promocode will fail bcoz it will load late after clicking checkout
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));  //explicit wait

		String[] items={"Cucumber","Brocolli","Beetroot"};
		addItems(driver,items);//calling method
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));//wait until box visisble in front screen

		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		
		//explicit wait
//		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		//most common explicit wait,target only one element
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
	}
	//new method created to keep code clean
	public static void addItems(WebDriver driver,String[] items) {
		List <WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		int j=0;
		
		for(int i=0;i<products.size();i++) {
			String[] name=products.get(i).getText().split("-");
			String Formattedname=name[0].trim();
		
			List items1=Arrays.asList(items);
			if(items1.contains(Formattedname)) {
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				//no break for lists.
				if(j==items.length) {
					break;
				}
			}
		}
	}

}


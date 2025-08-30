package Shoppingcart;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Fluentwait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.findElement(By.xpath("//div[@id='start']/button")).click();
		//fluent wait
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(3))
				.ignoring(NoSuchElementException.class);
		
		  WebElement foo = wait.until(new Function<WebDriver, WebElement>() {
			  //apply keyword applies the given function to argument
			     public WebElement apply(WebDriver driver) {
			       if (driver.findElement(By.xpath("//div/h4[contains(text(),'Hello World!')]")).isDisplayed()) {
			    	   return driver.findElement(By.xpath("//div/h4[contains(text(),'Hello World!')]"));
			       }
			       return null;
			     }
			   });		
		  System.out.println(driver.findElement(By.xpath("//div/h4[contains(text(),'Hello World!')]")).getText());
		  
		  //when this method is being executed, it is requested to return webelement, so as the element will not be present in
		  //the source it returns nosuchelement and hence fluent wait thinks of polling again after 3sec
		  //after 15sec, when it displays, it returns webelement.and proceed with next step after 30sec it will fail
	}

}

package Shoppingcart;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

	public static void main(String[] args) throws InterruptedException {
System.out.println("Hi , this is devlop branch");
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		int j=0;
		String[] items={"Cucumber","Brocolli","Beetroot"};//input array
		Thread.sleep(3000);
		List <WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));//list to loop
		for(int i=0;i<products.size();i++) {
			//Brocolli-1Kg
			String[] name=products.get(i).getText().split("-");//getting names
			String Formattedname=name[0].trim();
		
			//format name to get only vegetable name
			//check whether the name is present in array or not
			//convert array to arraylist for search.//array take less memory, arraylist used in complex situations, hence we declare array first, and in runtime we convert to arraylist
			List items1=Arrays.asList(items);
			if(items1.contains(Formattedname)) {//to only click add to cart of input items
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

// if we see texts changing, we should not use it as locator., it may vary the indexes value and giving delay also not work, use only static words as locators.


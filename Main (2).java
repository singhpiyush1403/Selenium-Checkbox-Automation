import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class SimpleCheckbox {
    public static void main(String[] args) {
    	ChromeDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://echoecho.com/htmlforms09.htm");
    	WebElement boxes = driver.findElement(By.xpath("//input[@type='checkbox']"));
    	List<WebElement> checkboxlist = boxes.findElements(By.tagName("input"));
    	
    	System.out.println("Total Available website checkboc:"+ checkboxlist.size());
    	for(int i=0; i<checkboxlist.size(); i++) {
    		

    			}
    		}

    }




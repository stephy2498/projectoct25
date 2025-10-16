package org.git;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown2 {
	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.softwaretestingmaterial.com/sample-webpage-to-automate/");
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement drpdown=driver.findElement(By.xpath("(//select[@class='spTextField'])"));
	
	Select s=new Select(drpdown);
	//index
    s.selectByIndex(0);
	
	//value
    s.selectByValue("manualtesting");
	//text
	s.selectByVisibleText("Agile Methodology");
	
	//all options
	List<WebElement> options=s.getOptions();

    for(int i=0;i<options.size();i++) {	
    	WebElement option=options.get(i);
        String text=option.getText();
		System.out.println(text);
		}
    
    //all selected value
    List<WebElement>alloptions=s.getAllSelectedOptions();
    for(int i=0;i<alloptions.size();i++) {
      WebElement alloption=alloptions.get(i);
      String text2=alloption.getText();
      System.out.println(text2);
    }
    //  first selected option
     WebElement firstoption=s.getFirstSelectedOption();
     String txt3=firstoption.getText();
     System.out.println(txt3);
     
     //deselected 
     //index
     s.deselectByIndex(0);
 	
 	//value
     s.deselectByValue("manualtesting");
 	//text
 	s.deselectByVisibleText("Agile Methodology");
 	
		
	
	
	
	
	
	
	}

}


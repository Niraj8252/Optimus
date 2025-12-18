package practice;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AAAAPractice {
	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("http://localhost:60049/");
		driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		driver.findElement(By.id("txtPassword")).sendKeys("Ecg@2024");
		driver.findElement(By.id("btnLogin")).click();
		driver.findElement(By.xpath("//div[@id='DashboardIconList']//div[@class='col-md-2']//h5[text()='Master data dashboard']")).click();
		



		JavascriptExecutor js = (JavascriptExecutor) driver;
		//		    js.executeScript("arguments[0].scrollIntoView();", el);


		//	String functionsString= "Clinic Test51";
		//		WebElement element=	driver.findElement(By.xpath("//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersFunctions.html']"));
		//		element.click();
		//		 WebElement ele =	driver.findElement(By.xpath("//div[@id='tblFunction_paginate']//ul//li[@id='tblFunction_next']//a[text()='Next']"));
		//		JavascriptExecutor js = (JavascriptExecutor) driver;
		//		js.executeScript("window.scrollBy(0,500)");
		//		js.executeScript("argument[0].scrollIntoView()", ele);
		//		List<WebElement> list = driver.findElements(By.xpath("//tbody[@id='tblFunctionBody']//tr//td[3]"));
		//		for(WebElement s : list) {
		//			String text = s.getText();
		//			System.out.println(list.size());
		//			System.out.println(text);
		//			if( !text.equals(functionsString))  {
		//		
		//				driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']")).click();
		//						break; 
		//			} 
		//				  else { ele.click();
		//				  js.executeScript("window.scrollBy(0,500)");
		// 			  driver.findElement(By.xpath("//td[contains(text(),'"+functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']")). click(); 
		//				  }
		//				 
		//		}
		driver.findElement(By.xpath("//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersFunctions.html']")).click();	
		String functionsString= "Clinic TesthPf";
		boolean flag = false;
		List<WebElement> page = driver.findElements(By.xpath("//div[@id ='tblFunction_paginate']//ul[@class='pagination']//li//a[@aria-controls='tblFunction']"));
		for(int i=1+1; i<=page.size()-1; i++) {
			int rows = driver.findElements(By.xpath("//tbody[@id='tblFunctionBody']//tr")).size();

			for(int j=1; j<=rows; j++) {
				String data= driver.findElement(By.xpath("//tbody[@id='tblFunctionBody']//tr["+j+"]//td[3]")).getText();
				if(data.equals(functionsString)) {
					driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblFunctionBody']//a[@href='#']")).click();	
					flag=true;
					break;
				}
			}
			if(flag) {
				break;
			}else {
				driver.findElement(By.xpath("//div[@id='tblFunction_paginate']//ul//li[@id='tblFunction_next']//a[text()='Next']")).click();
			}
		}
		
//		driver.findElement(By.xpath("//h3[text()='Ehr Masters ']/../following-sibling::div[@class='box-body']//a[@href='MastersIngredient.html']")).click();	
//		String functionsString= "Ingredient Test";
//		boolean flag = false;
//		List<WebElement> page = driver.findElements(By.xpath("//div[@id ='tblIngredient_paginate']//ul[@class='pagination']//li//a[@aria-controls='tblIngredient']"));
//		for(int i=1+1; i<=page.size()-1; i++) {
//			int rows = driver.findElements(By.xpath("//tbody[@id='tblIngredientBody']//tr")).size();
//
//			for(int j=1; j<=rows; j++) {
//				String data= driver.findElement(By.xpath("//tbody[@id='tblIngredientBody']//tr["+j+"]//td[3]")).getText();
//				if(data.equals(functionsString)) {
//					driver.findElement(By.xpath("//td[contains(text(),'"+ functionsString+"')]/ancestor::tbody[@id='tblIngredientBody']//a[@href='#']")).click();	
//					flag=true;
//					break;
//				}
//			}
//			if(flag) {
//				break;
//			}else {
//				driver.findElement(By.xpath("//div[@id='tblIngredient_paginate']//ul//li[@id='tblIngredient_next']//a[text()='Next']")).click();
//			}
//		}
	}

}

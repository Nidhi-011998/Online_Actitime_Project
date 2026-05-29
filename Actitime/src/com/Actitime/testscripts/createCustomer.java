package com.Actitime.testscripts;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.Actitime.generic.BaseClass;
import com.Actitime.pom.EnterTimeTrack;
import com.Actitime.pom.TaskList;

@Listeners(com.Actitime.generic.ListnersImplementation.class)
public class createCustomer extends BaseClass{   
	@Test
	public void createCust() throws InterruptedException {
		EnterTimeTrack e = new EnterTimeTrack(driver);
		e.getTaskTab().click();
		TaskList t = new TaskList(driver);
		t.getAddnewbtn().click();
		t.getNewCustomerBtn().click();
		t.getCustomerNameTbx().sendKeys("HDFC_1");
		t.getCustomerDescriptionTbx().sendKeys("Banking Project");
		t.getSelectCustemerDropdown().click();	
		
//		Thread.sleep(3000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		wait.until(ExpectedConditions.elementToBeClickable(t.getOurComanyDropdown()));
//		js.executeScript("arguments[0].click();", t.getOurComanyDropdown());
		//t.getOurComanyDropdown().click();
		
//----------------------------------------------------------------------
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		wait.until(ExpectedConditions.elementToBeClickable(t.getSelectCustemerDropdown()));
//		js.executeScript("arguments[0].click();", t.getSelectCustemerDropdown());
//		WebElement company = wait.until(
//			ExpectedConditions.visibilityOf(t.getOurComanyDropdown())
//		);
//		js.executeScript("arguments[0].scrollIntoView(true);", company);
//		js.executeScript("arguments[0].click();", company);
		
		Reporter.log("Create Customer",true);
		//		EnterTimeTrack e = new EnterTimeTrack(driver);
		//		WebElement logut = e.getLogoutBtn();
		//		WebDriverCommonLib w = new WebDriverCommonLib();
		//		w.mouseHover(driver, logut);
		//Assert.fail();
	}
}

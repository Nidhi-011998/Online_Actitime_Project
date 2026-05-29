package com.Actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskList {
   @FindBy(xpath="//div[@class='addNewButton']")
   private WebElement addnewbtn;
   
   @FindBy(xpath ="//div[text()='New Customer']")
   private WebElement newCustomerBtn;
   
   @FindBy(xpath="(//input[@placeholder='Enter Customer Name'])[2]")
   private WebElement customerNameTbx;
   
   @FindBy(xpath="//textarea[@placeholder='Enter Customer Description']")
   private WebElement customerDescriptionTbx;
   
   @FindBy(xpath="//div[contains(@class,'emptySelection')]")
   private WebElement selectCustemerDropdown;
   
   @FindBy(xpath="//div[@class='itemRow cpItemRow selected' and text()='Our company']")
   private WebElement ourComanyDropdown;
   
   @FindBy(xpath="//div[text()='Create Customer']")
   private WebElement createCustomerBtn;
   
   public TaskList(WebDriver driver) {
	   PageFactory.initElements(driver, this);
   }

   public WebElement getAddnewbtn() {
	return addnewbtn;
   }

   public WebElement getNewCustomerBtn() {
	return newCustomerBtn;
   }

   public WebElement getCustomerNameTbx() {
	return customerNameTbx;
   }

   public WebElement getCustomerDescriptionTbx() {
	return customerDescriptionTbx;
   }

   public WebElement getSelectCustemerDropdown() {
	return selectCustemerDropdown;
   }

   public WebElement getOurComanyDropdown() {
	return ourComanyDropdown;
   }

   public WebElement getCreateCustomerBtn() {
	return createCustomerBtn;
   }

   public void setCustomerDescriptionTbx(WebElement customerDescriptionTbx) {
	   customerDescriptionTbx.sendKeys("BankingProject");
   }
   
   
}

package com.crm.Vtiger.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.LoginPage;

public class Baseclass {
	public static WebDriver driver;
	Filelibrary f=new Filelibrary();
	@BeforeSuite
	public void databaseConnection() {
		Reporter.log("database connected",true);
	}
	@BeforeTest
	public void launchBrowser() throws IOException {
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
		String URL = f.readDataFromproperty("url");
		driver.get(URL);
		Reporter.log("BROWSER LAUNCHED AND NAVIGATED TO VTIGER");
		
	}
	@BeforeMethod
	public void login() throws IOException {
		LoginPage lp=new LoginPage(driver);
		String UN = f.readDataFromproperty("username");
		String PW = f.readDataFromproperty("password");
		lp.login(driver, UN, PW);
		Reporter.log("logged in successfully",true);
		
	}
	
	@AfterMethod
	public void logout() {
		WebElement element = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		Reporter.log("logged out successfully",true);
		
		
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
		Reporter.log("browser closed",true);
	}
	@AfterSuite
	public void disconnectDataBase() {
		Reporter.log("database disconnected",true);
	}
	
	

}

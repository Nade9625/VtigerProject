package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//decleration
	@FindBy(name = "user_name")
	private WebElement untbx;
	
	@FindBy(name = "user_password")
	private WebElement pwdtbx;
	
	@FindBy(id = "submitButton")
	private WebElement loginbtn;
	
	//initilization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwdtbx() {
		return pwdtbx;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	//bussiness logic 
	public void login(WebDriver driver,String un,String pw) {
		LoginPage lp=new LoginPage(driver);
		lp.getUntbx().sendKeys(un);
		lp.getPwdtbx().sendKeys(pw);
		lp.getLoginbtn().click();
	}
	

}

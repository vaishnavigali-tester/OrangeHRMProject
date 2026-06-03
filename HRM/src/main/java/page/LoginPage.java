package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By username=By.name("username");
	  
	By password=By.name("password");
	
	By loginbtn=By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
	
	
	public void enterUsername(String user) 
	{

        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) 
    {

        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() 
    {

        driver.findElement(loginbtn).click();
    }
    
    public void login(String user, String pass) 
    {

        enterUsername(user);

        enterPassword(pass);

        clickLogin();
    }
	}


package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class Testing1 {
	WebDriver driver;
  @Test
  public void test1() throws InterruptedException {
	  driver.findElement(By.id("usernameInput-input")).sendKeys("dfdf$%^");
		driver.findElement(By.id("password-input")).sendKeys("passwrod123");
		driver.findElement(By.id("signIn")).click();
		Thread.sleep(2000);
		//verify actual and expected error message 
		
		String expectedErr = "Please enter a username or card number without special characters.";
		String actualErr = driver.findElement(By.id("UsernameTextField__errors-usernameInput")).getText();//Read through Selenium
		System.out.println(actualErr);
		Assert.assertEquals(expectedErr, actualErr);
}
  @Test
  public void test2()
  {
	  System.out.println("Testing 2");
  }
  @Test
  public void test3()
  {
	  System.out.println("Testing 3");
  }
  @BeforeMethod
  public void beforeMethod() {
	  driver = new FirefoxDriver();
	  driver.get("https://auth.scotiaonline.scotiabank.com/online?oauth_key=GLkjQJTB6AY&oauth_key_signature=eyJraWQiOiJrUFVqdlNhT25GWUVDakpjMmV1MXJvNGxnb2VFeXJJb2tCbU1oX3BiZXNVIiwidHlwIjoiSldUIiwiYWxnIjoiUlMyNTYifQ.eyJyZWZlcmVyIjoiaHR0cHM6Ly93d3cuc2NvdGlhYmFuay5jb20vIiwicmFyIjpmYWxzZSwib2F1dGhfa2V5IjoiR0xralFKVEI2QVkiLCJjb25zZW50X3JlcXVpcmVkIjpmYWxzZSwicmVkaXJlY3RfdXJpIjoiaHR0cHM6Ly93d3cuc2NvdGlhb25saW5lLnNjb3RpYWJhbmsuY29tL29ubGluZS9sYW5kaW5nL29hdXRobGFuZGluZy5ibnMiLCJleHAiOjE3NTE1NTY2MDEsImlhdCI6MTc1MTU1NTQwMSwianRpIjoiNThiNTNlMmMtNTJiYy00MGNhLWFiMzAtMWJlYjBmM2RiYzBlIiwiY2xpZW50X2lkIjoiOGVlOTBjMzktMWM1Mi00ZmY0LThhZTYtYTdiNTRjNTM5OTMzIiwiY2xpZW50X21ldGFkYXRhIjp7IkNoYW5uZWxJRCI6IlNPTCIsIkFwcGxpY2F0aW9uQ29kZSI6Ikg3In0sImlzc3VlciI6Imh0dHBzOi8vcGFzc3BvcnQuc2NvdGlhYmFuay5jb20ifQ.KgERAgrFXZC3dYkt6YGA5DCMYW_fu8Jo8bi9WujGXvMyEz8YseaWBrac_JqhpGKEvn2zzpmFmw7ez-z8xXn8DSN5OFJ5OwN871DeNxdlNntNZ4sKx14j19BoyzebFNFp5Vn5Vp-y7WkRc65Pq8t_kjgx29f7gn-yCD1JF3y1Yeqkg0bneQvCC0xgtFGdTn8h7gTt7BCsiSDTxOxfh4mvkjLS8CKIR9OqrxUycJr6txjotKO73s_Pt8IxmBW5cm1W9nq8vLfW4JwVdGrMiV0_dQ7IBph7n57aaww02zo2rCdC6oYXrJAgiSe6akaYZhPExVf6Vguj1hc1P5Ht4w7qbA&preferred_environment=");
	  System.out.println("Before Method");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
	  System.out.println("AfterMethod");
  }

}

package com.cucumber.bdd.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	 WebDriver driver;
	 
	@Given("Open any browser")
	public void open_any_browser() {
	   driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  
	}

	@Given("Go to the application with link")
	public void go_to_the_application_with_link() {
	  driver.get("file:///C:/Users/kcros/OneDrive/Desktop/qa_online%20Banking%20monthly_yearly%20statement%20-bug%20practice.html");
	  
	}

	@When("Put valid user")
	public void put_valid_user() {
	  driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch44");
	  
	}

	@When("Put valid password")
	public void put_valid_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student123@");
	  
	}

	@When("Click the login button")
	public void click_the_login_button() {
		driver.findElement(By.xpath("//*[@value='Login']")).click();
		
	}

	@Then("Login should be successful & logout button should visible")
	public void login_should_be_successful_logout_button_should_visible() {
		Boolean LogoutButtonStatus=driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
		System.out.println("Logout Button Display = "+LogoutButtonStatus);
		
		driver.quit();
	}

	@When("Put invalid password")
	public void put_invalid_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student12df");
	  
	}

	@Then("Login should be failed & logout button should not be visilbe")
	public void login_should_be_failed_logout_button_should_not_be_visilbe() {
		
			try {
				Boolean LogoutButtonStatus=driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
				System.out.println("Logout Button Display = "+LogoutButtonStatus);
			} catch (Exception e) {
				
			}
			
			driver.quit();	
	}
	@When("the user enters a invalid username")
	public void the_user_enters_a_invalid_username() {
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("frdytywgy");
	  
	}

	@When("the user enters a invalid password")
	public void the_user_enters_a_invalid_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("bvhhhjsjsh");
	  
	}



	@Then("the login should be failed & logout button should not be visible")
	public void the_login_should_be_failed_logout_button_should_not_be_visible() {
	  
			try {
				Boolean LogoutButtonStatus=driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
				System.out.println("Logout Button Display = "+LogoutButtonStatus);
			} catch (Exception e) {
				
			}
		
			driver.quit();
	}

	@When("the user enters a valid password")
	public void the_user_enters_a_valid_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student123@");
	  
	}

	@When("the user enters a empty username")
	public void the_user_enters_a_empty_username() {
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("");
	  
	}

	@When("the user enters a empty password")
	public void the_user_enters_a_empty_password() {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("");
	  
	}

	@When("the user enters a valid username")
	public void the_user_enters_a_valid_username() {
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch44");
	  
	}


	
	
}

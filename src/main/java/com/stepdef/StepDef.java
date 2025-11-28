package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef {

	WebDriver driver;
	
	@Given("Open the browser")
	public void open_the_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Given("pass the PracticeAutomation website URL {string}")
	public void pass_the_practice_automation_website_url(String URL) {
		driver.get(URL);
		
	}

	@When("Enter the username {string}")
	public void enter_the_username(String username) {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(username);
	}

	@When("Enter the password {string}")
	public void enter_the_password(String password) {
		driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys(password);
	}

	@When("Click on Submit button")
	public void click_on_submit_button() {
		driver.findElement(By.xpath("//button[text() = 'Submit']")).click();
	}

	@Then("validate Login is successful")
	public void validate_login_is_successful() {
		Boolean status = driver.findElement(By.xpath("//a[contains(text(), 'Log out')]")).isDisplayed();
		System.out.println("Log out button there or not = " + status);
	}

	@Given("Quit all browser")
	public void quit_all_browser() {

		driver.quit();
	}

}

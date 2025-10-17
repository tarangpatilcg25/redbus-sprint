package com.capgemini.sprint.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.capgemini.sprint.hooks.Hooks;

public class BasePage {
	WebDriver driver;
	WebDriverWait wait;

	public BasePage() {
		// TODO Auto-generated constructor stub
		this.driver = Hooks.driver;
		this.wait = Hooks.wait;
	}

	public void sendKeysToName(String keys, String name) {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name(name))).sendKeys(keys);
	}

	public void implicitlyWait(Duration duration) {
		driver.manage().timeouts().scriptTimeout(duration);
	}

	public void click(By by) {
		driver.findElement(by).click();
	}
}

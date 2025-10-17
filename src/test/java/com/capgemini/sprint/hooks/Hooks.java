package com.capgemini.sprint.hooks;

import java.time.Duration;

import org.junit.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;

public class Hooks {
	public static WebDriver driver;
	public static WebDriverWait wait;

	@Before
	public void setup() {
		Hooks.driver = new ChromeDriver();
		Hooks.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	@After
	public void tearDown() {
		Hooks.driver.quit();
	}
}

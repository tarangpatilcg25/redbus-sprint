package com.capgemini.sprint.pages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchBusPage extends BasePage {
	public void goToHomepage() {
		driver.get("https://redbus.in");
		driver.manage().window().maximize();
	}

	public void makeSource(String source) {
		if (source.equals("null"))
			return;

		wait.until(d -> {
			System.out.println(d.findElements(By.cssSelector("div[role='button']")).size());
			return d.findElements(By.cssSelector("div[role='button']")).size() > 3;
		});
		driver.findElements(By.cssSelector("div[role='button']")).get(0).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#srcDest")));
		driver.findElement(By.cssSelector("input#srcDest")).sendKeys(source);
		wait//
				.until(d -> d//
						.findElements(By.cssSelector("div[role='option']"))//
						.stream()//
						.anyMatch(i -> i.getText().contains(source)));
		List<WebElement> options = driver.findElements(By.cssSelector("div[role='option']"));
		for (WebElement option : options)
			if (option.getText().contains(source)) {
				option.click();
				break;
			}
	}

	public void makeDest(String destination) {
		if (destination.equals("null"))
			return;
		driver.findElements(By.cssSelector("div[role='button']")).get(2).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div[role='dialog']")));
		driver//
				.findElement(By.cssSelector("div[role='dialog']"))//
				.findElement(By.tagName("input"))//
				.sendKeys("Kolhapur");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<WebElement> options = driver.findElements(By.cssSelector("div[role='option']"));
		for (WebElement option : options) {
			if (option.getText().contains(destination)) {
				option.click();
				break;
			}
		}
	}

	public void setDate(String date) {
		driver.findElements(By.cssSelector("div[role='button']")).get(3).click();
		wait.until(d -> d.findElement(By.cssSelector("div[role='dialog']"))//
				.findElements(By.tagName("span")).size() >= 28);
		List<WebElement> spans = driver.findElement(By.cssSelector("div[role='dialog']"))//
				.findElements(By.tagName("span"));
		for (WebElement span : spans) {
			if (span.getText().contains(date)) {
				span.click();
				break;
			}
		}
	}

	public void searchBuses() {
		click(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/button"));
	}

	public void checkToast(String toastText) {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("[class^='snackbarprimary']")));
		assertEquals(toastText, driver.findElement(By.cssSelector("[class^='snackbarprimary']")).getText());
	}

	public void verifyResultPage() {
		wait.until(d -> d.findElements(By.xpath("//div[starts-with(@class, 'busesFoundText')]")).size() > 0);
		WebElement element = driver.findElement(By.xpath("//div[starts-with(@class, 'busesFoundText')]"));
		assertTrue(element.getText().contains("buses found"));

	}

	public void tearDown() {
		driver.quit();
	}
}

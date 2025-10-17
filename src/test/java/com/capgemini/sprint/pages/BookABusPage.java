package com.capgemini.sprint.pages;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BookABusPage extends BasePage {

	public void selectBus(String travelsName) {
		List<WebElement> allTravels = wait//
				.until(ExpectedConditions.presenceOfElementLocated(By.tagName("ul")))//
				.findElements(By.tagName("li"))//
				.stream()//
				.map(i -> i.findElement(By.cssSelector("[class^='travelsName']")))//
				.toList();
		for (WebElement travels : allTravels) {
			System.out.println(travels.getText());
			if (travels.getText().contains(travelsName)) {
				new Actions(driver).scrollToElement(travels).scrollByAmount(0, 200).perform();
				travels.click();
			}
		}
	}

	public void selectSeat(String seatNumber) {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id(seatNumber))).click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@id=\"leaner-funnel-popup\"]/div[4]/div/div[2]/div/div/div/div[1]/div/div/button")))
				.click();
	}

	public void selectBoardingPoint(String boardingPoint) {
		System.out.println(boardingPoint);
		// Write code here that turns the phrase above into concrete actions
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("[role='radiogroup']"))).get(1)
				.findElements(By.cssSelector("[role='radio']"))//
				.stream()//
				.forEach(i -> {
					if (i.findElement(By.cssSelector("[class^='name']")).getText().contains(boardingPoint))
						i.click();
				});
	}

	public void selectDroppingPoint(String droppingPoint) {
		// Write code here that turns the phrase above into concrete actions
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("[role='radiogroup']"))).get(2)
				.findElements(By.cssSelector("[role='radio']"))//
				.stream()//
				.forEach(i -> {
					if (i.findElement(By.cssSelector("[class^='name']")).getText().contains(droppingPoint))
						i.click();
				});
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (driver.findElements(By.xpath("//*[@id=\"leaner-funnel-popup\"]/div[4]/div/div[3]/div/div/button"))
				.size() > 0)
			driver.findElement(By.xpath("//*[@id=\"leaner-funnel-popup\"]/div[4]/div/div[3]/div/div/button")).click();

	}

	public void enterDetails(int sheetRow) {
		File dataExcelFile = new File("src/test/resources/sheets/data.xlsx");
		XSSFWorkbook workbook = null;
		try {
			workbook = new XSSFWorkbook(dataExcelFile);
		} catch (InvalidFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (workbook == null) {
			System.err.println("problems while creating XSSFWorkbook. Abort.");
			return;
		}
		XSSFRow row = workbook.getSheetAt(0).getRow(sheetRow);
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("Phone *")))
				.sendKeys(row.getCell(0).getStringCellValue());

		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("0_5")))
				.sendKeys(row.getCell(1).getStringCellValue());

		wait.until(ExpectedConditions.elementToBeClickable(By.id("0_201"))).click();

		List<WebElement> states = driver//
				.findElements(By.cssSelector("[role='dialog']"))//
				.get(1)//
				.findElement(By.cssSelector("[role='radiogroup']"))//
				.findElements(By.cssSelector("[role='radio']"));
		for (WebElement state : states)
			if (state.getText().contains(row.getCell(2).getStringCellValue())) {
				state.click();
				break;
			}

		wait.until(ExpectedConditions.elementToBeClickable(By.id("0_4"))).sendKeys(row.getCell(3).getStringCellValue());
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name("1_1"))).sendKeys(row.getCell(4).getRawValue());
		if (row.getCell(5).getStringCellValue().equals("M"))
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[contains(text(),'Male')]")))
					.click();
		else
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[contains(text(),'Female')]")))
					.click();

		driver.findElement(By.id("insuranceRejectText")).click();
		driver.findElement(By.xpath("//*[@id=\"custInfoFooter\"]/div/div/div[2]/button")).click();
	}

	public void checkPaymentPage() {
		System.out.println(wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1"))).getText());
	}

	public void tearDown() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.quit();
	}
}

package com.capgemini.sprint.stepDefinition;

import com.capgemini.sprint.pages.BookABusPage;
import com.capgemini.sprint.pages.SearchBusPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookABus {

	SearchBusPage searchBusPage = new SearchBusPage();
	BookABusPage bookABusPage = new BookABusPage();

	@Given("I am on results page")
	public void i_am_on_results_page() {
		searchBusPage.goToHomepage();
		searchBusPage.makeSource("Kukatpally");
		searchBusPage.makeDest("Kolhapur");
		searchBusPage.setDate("21");
		searchBusPage.searchBuses();
	}

	@When("I select the bus {string}")
	public void i_select_the_bus(String travelsName) {
		bookABusPage.selectBus(travelsName);
	}

	@When("I select seat {string}")
	public void i_select_seat(String seatNumber) {
		bookABusPage.selectSeat(seatNumber);
	}

	@When("I select boarding point {string}")
	public void i_select_boarding_point(String boardingPoint) {
		bookABusPage.selectBoardingPoint(boardingPoint);
	}

	@When("I select dropping point {string}")
	public void i_select_dropping_point(String droppingPoint) {
		bookABusPage.selectDroppingPoint(droppingPoint);
	}

	@When("I enter details from datasheet row {int}")
	public void i_enter_details_excel(int sheetRow) {
		bookABusPage.enterDetails(sheetRow);
	}

	@Then("I should be redirected to payment")
	public void i_should_be_redirected_to_payment() {
		bookABusPage.checkPaymentPage();
		bookABusPage.tearDown();
	}
}

package com.capgemini.sprint.stepDefinition;

import com.capgemini.sprint.pages.SearchBusPage;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchBus {
	SearchBusPage searchBus = new SearchBusPage();

	@Given("I am on homepage")
	public void i_am_on_homepage() {
		searchBus.goToHomepage();
	}

	@Given("source is {string}")
	public void source_is(String source) {
		searchBus.makeSource(source);
	}

	@Given("destination is {string}")
	public void destination_is(String destination) {
		searchBus.makeDest(destination);
	}

	@Given("date is {string}")
	public void date_is(String date) {
		searchBus.setDate(date);
	}

	@When("I search for buses")
	public void i_search_for_buses() {
		searchBus.searchBuses();
	}

	@Then("I should get list of buses")
	public void i_should_get_list_of_buses() {
		searchBus.verifyResultPage();
	}

	@Then("I should get toast saying {string}")
	public void i_should_get_toast_saying(String string) {
		searchBus.checkToast(string);
	}

	@After
	public void tearDown() {
		searchBus.tearDown();
	}
}

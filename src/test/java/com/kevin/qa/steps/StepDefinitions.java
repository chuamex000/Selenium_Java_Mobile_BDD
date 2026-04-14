package com.kevin.qa.steps;

import com.kevin.qa.base.TestBase;
import com.kevin.qa.pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.net.MalformedURLException;

public class StepDefinitions {

    HomePage homePage;

    @Given("I open the ApiDemos app")
    public void i_open_the_api_demos_app() throws MalformedURLException {
        TestBase.setup();
        homePage = new HomePage();
    }

    @When("I click on Animation and Cloning")
    public void i_click_on_animation_and_cloning() {
        homePage.clickAnimation();
        homePage.clickCloning();
    }

    @When("I click on Animation and Loading")
    public void i_click_on_animation_and_loading() {
        homePage.clickAnimation();
        homePage.clickLoading();
    }

    @And("I click the Run button")
    public void i_click_the_run_button() {
        homePage.clickRun();
    }

    @Then("The animation should start successfully")
    public void the_animation_should_start_successfully() {
        boolean isStarted = homePage.isAnimationStarted();
        Assert.assertTrue(isStarted, "Error: Cloning Animation did not start!");
        System.out.println("Assertion Passed: Cloning Animation is active.");
    }

    @Then("The loading animation should start successfully")
    public void the_loading_animation_should_start_successfully() {
        boolean isStarted = homePage.isAnimationStarted();
        Assert.assertTrue(isStarted, "Error: Loading Animation did not start!");
        System.out.println("Assertion Passed: Loading Animation is active.");
    }
}
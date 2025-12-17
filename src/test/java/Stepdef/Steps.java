package Stepdef;

import Pages.Youtubepage;
import Reusablefile.Driverfactory;
import Reusablefile.UtilityClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class Steps {
    Youtubepage you=new Youtubepage(Driverfactory.driver);
    @Given("user is on youtube page")
    public void user_is_on_youtube_page() throws IOException {
    String value= UtilityClass.getPFData("URL");
        Driverfactory.driver.get(value);


    }
    @When("enter a text latest song")
    public void enter_a_text_latest_song() {
        you.searchsong("latestsong");
    }
    @When("click on search button")
    public void click_on_search_button() {
        you.entersong();
    }
    @Then("latest song display")
    public void latest_song_display() {

    }
    @When("wait for {int} second")
    public void wait_for_second(Integer timeInSec) throws InterruptedException
    {
        Thread.sleep(timeInSec*3000);
    }

    @Then("get text of that song")
    public void get_text_of_that_song() {

        System.out.println(you.getmusicworld());
    }
}

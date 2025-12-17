package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Youtubepage {
    @FindBy (xpath = "//input[@name='search_query']")
    private WebElement search;
    @FindBy (xpath = "(//button[@aria-label='Search'])[1]")
    private WebElement enter;
    @FindBy (xpath = "(//div[contains(@class,'metadata-snippet-container ')])[1]")
    private WebElement musicworld;
    public Youtubepage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void searchsong(String songname)
    {
        search.sendKeys(songname);
    }
    public void entersong()
    {
        enter.click();
    }
    public String getmusicworld()
    {
        return musicworld.getText();
    }
}

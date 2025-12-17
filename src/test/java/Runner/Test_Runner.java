package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\admin\\IdeaProjects\\Yt_automation\\src\\test\\java\\Feature\\yt.feature",
        glue ={"Core","Stepdef"}
      //  tags="",
       // plugin = {}
)

public class Test_Runner extends AbstractTestNGCucumberTests {
}

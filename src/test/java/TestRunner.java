import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@CucumberOptions(
        features = "src/test/java/feature",
        glue = "steps",
        monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {

}

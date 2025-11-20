package testhrm;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;
@CucumberOptions(
		features = {"src/test/java/features/loginhrm.feature"},
		dryRun  = !true,
		glue = {"orangedefinitions","hooks"},
		snippets = SnippetType.CAMELCASE 
)		
public class test2 extends AbstractTestNGCucumberTests {
}

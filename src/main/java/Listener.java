import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.logging.Logger;

public class Listener implements ITestListener {
    private static final Logger LOGGER = Logger.getLogger(Listener.class.getName());
    private WebDriver driver;

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("Test Started: " + result.getMethod().getMethodName());

        driver = new ChromeDriver();
        driver.get("https://www.ebay.com");
        LOGGER.info("Navigated to eBay: https://www.ebay.com");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("Test Passed: " + result.getMethod().getMethodName());
        cleanup();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.severe("Test Failed: " + result.getMethod().getMethodName());
        cleanup();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warning("Test Skipped: " + result.getMethod().getMethodName());
        cleanup();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        LOGGER.info("Test Failed but within success percentage: " + result.getMethod().getMethodName());
        cleanup();
    }

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("Test Suite Finished: " + context.getName());
    }

    private void cleanup() {
        if (driver != null) {
            driver.quit();
            LOGGER.info("WebDriver closed");
        }
    }
}
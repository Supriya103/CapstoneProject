package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	 private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	            String reportPath = System.getProperty("user.dir") + "/reports/NopCommerceReport.html";
	            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

	            spark.config().setTheme(Theme.STANDARD);
	            spark.config().setDocumentTitle("NopCommerce Automation Report");
	            spark.config().setReportName("Test Execution Report");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);
	        }
	        return extent;
	    }
}

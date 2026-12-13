package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

// 创建ExtentManager class来管理ExtentReports对象 (该对象用于生成测试报告)
public class ExtentManager {
	
	private static ExtentReports report;
	
	// 该方法保证只有一个ExtentReports实例被创建和在整个测试过程中使用
	public static ExtentReports getInstance() {
		if (report == null) {
			report = new ExtentReports();
			report.attachReporter(new ExtentSparkReporter("test-output/ExtentReport.html"));
		}
		return report;
	}

}

package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTestCase extends BaseTest {
	
	@Test
	public void testLogin() {
		
		// 下面这个page对象是从BaseTest类中继承过来的，page 被传入 LoginPage 和 HomePage,
		// 它们使用同一个浏览器页面（同一tab页）进行操作
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);
		
		test.info("Navigating to login page and performing login");
		loginPage.navigate();
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLoginButton();
		assertThat(page.getByText("Time at Work")).isVisible();
		
		homePage.clickTimeLink();
		
	}
	
	@Test
	public void testLoginWithInvalidInput() {
		
		LoginPage loginPage = new LoginPage(page);		

		test.info("Navigating to login page and performing login");
		loginPage.navigate();
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin");
		loginPage.clickLoginButton();
		assertThat(page.getByText("Time at Work")).isVisible();		

	}

}

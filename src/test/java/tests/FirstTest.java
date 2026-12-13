package tests;

import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FirstTest {
	
	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {// Initialize Playwright: Start by creating a Playwright instance in a try-with-resources block
			
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Launch a Browser
			Page page = browser.newPage(); // Create a New Page. (This page is where all interactions will occur.)
			
			page.navigate("https://google.com"); // Navigate to a target URL
			
			assertThat(page).hasTitle("Google"); // Perform Assertions
			                                     // 这里还可以加上： Interact with Elements on the page.
			System.out.println("The title of the page is: " + page.title());
			
			browser.close(); // Close browser with the page. (try-with-resources 只会自动关闭 Playwright 实例， 不会自动关闭 Browser 对象。)
		}		
	}

}
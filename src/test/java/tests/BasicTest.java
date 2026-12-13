package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTest extends BaseTest {

	@Test
	public void testTitle() {
		page.navigate("https://google.com");
		assertThat(page).hasTitle("Google");
		System.out.println("The title of the page is: " + page.title());
	}

}

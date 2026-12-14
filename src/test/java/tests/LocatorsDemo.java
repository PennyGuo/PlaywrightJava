package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LocatorsDemo extends BaseTest {
	
	@Test
	public void testAllLocators() {

		page.navigate("https://trytestingthis.netlify.app/");
		
		// Locate the first name input field using ID locator
		page.locator("#fname").fill("John");
		// Locate the last name input field using name locator
		page.locator("input[name='lname']").fill("Doe");
		
		// Select radio button using value, type and nth locators
		page.locator("input[value='male']").check();		
		page.locator("input[type='radio']").nth(1).check();// nth(index) 是 Playwright 的定位集合筛选方法，用于从多个匹配元素中选择指定位置的元素。
		
		// Select dropdown list option
		page.locator("select#option").selectOption("option 2");
		// Select multiple checkboxes by any way of below 3
		//page.locator("input[type='checkbox'][value='Option 1']").check();
		//page.locator("input[name='option1']").check();
		page.getByLabel("Option 1").check();
		
		// Fill date input field using xpath locator (avoid using XPath locator if possible, but sometimes needed)
		page.locator("//input[@type='date']").fill("2026-01-01");
		
		// Use visible text locator
		page.getByText("Double-click me").click();
		
		// Use role locator
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
		
	}

}

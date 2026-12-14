package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	// 定义成员变量：page (This allows the class to interact with the web page.)
	private Page page;
	// 定义成员变量：Locators (This is a good practice to keep locators organized and easily maintainable.)
	// 下面使用CSS 选择器（CSS Selector）来定位页面中的元素
	private final String usernameInput = "input[name='username']";//name为'username'的input field
	private final String passwordInput = "input[name='password']";
	private final String loginButton = "button[type='submit']";//type为'submit'的button field
	
	// Constructor to initialize the page instance. (This allows the class to use this page instance for interactions.)
	public LoginPage(Page page) {
		// 左边的 page：当前 LoginPage 对象的成员变量
		// 右边的 page：构造器接收到的参数，表示当前测试中使用的 Playwright Page 对象
		this.page = page;
	}
	
	// Define Action Methods to interact with the page elements. 
	public void navigate() {
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	public void enterUsername(String username) {
		page.fill(usernameInput, username);
	}
	public void enterPassword(String password) {
		page.fill(passwordInput, password);
	}
	public void clickLoginButton() {
		page.click(loginButton);
	}
	
	/**
     * 完整登录操作（最常用的复用方法）
     * 其它测试只需要调用这一行即可完成登录
     */	
	public HomePage login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLoginButton();
		// 登录成功后返回下一个页面对象，方便链式操作
		return new HomePage(page);
	}

}

package tests;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HelloTest {
	static Playwright playwright;
	static Browser browser;
	BrowserContext context;
	Page page;

	@BeforeAll
	static void setup() {
	playwright = Playwright.create();

	browser = playwright.chromium().launch(
	new BrowserType.LaunchOptions()
	.setHeadless(true)
	);
	}

	@BeforeEach
	void createContext() {
	context = browser.newContext();
	page = context.newPage();
	}

	@Test
	void verifyGoogle() {
	page.navigate("https://www.google.com");

	System.out.println(page.title());

	Assertions.assertTrue(page.title().contains("Google"));
	}

	@AfterEach
	void closeContext() {
	context.close();
	}

	@AfterAll
	static void teardown() {
	browser.close();
	playwright.close();

}
}

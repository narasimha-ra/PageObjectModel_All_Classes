package Tests;

import org.testng.annotations.Test;

import Base.BaseTestforParallelTesting;

public class GoogleSearchTest extends BaseTestforParallelTesting {

	@Test
	public void testGoogleSearch() throws InterruptedException {
		getDriver().get("https://www.google.com");
		Thread.sleep(2000);
		System.out.println("Title (Google): " + getDriver().getTitle());
		System.out.println("Thread ID (Google): " + Thread.currentThread().getId());
	}
}
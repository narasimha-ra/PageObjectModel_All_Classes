package Tests;

import org.testng.annotations.Test;

import Base.BaseTestforParallelTesting;

public class WikipediaSearchTest extends BaseTestforParallelTesting {

	@Test
	public void testWikipediaSearch() throws InterruptedException {
		getDriver().get("https://www.wikipedia.org");
		Thread.sleep(2000);
		System.out.println("Title (Wikipedia): " + getDriver().getTitle());
		System.out.println("Thread ID (Wikipedia): " + Thread.currentThread().getId());
	}
}
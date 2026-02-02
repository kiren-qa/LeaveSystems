package utils;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrokenLinksChecker {

	public static void checkBrokenLinks(WebDriver driver) {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		List<WebElement> images = driver.findElements(By.tagName("img"));

		for (int i = 0; i < images.size(); i++) {
			links.add(images.get(i));
		}

		for (int i = 0; i < links.size(); i++) {
			WebElement element = links.get(i);
			String url = element.getAttribute("href");
			if (url == null || url.trim().isEmpty()) {
				url = element.getAttribute("src");
			}
			if (url == null || url.trim().isEmpty()) {
				continue;
			}
			verifyLink(url);
		}
	}

	private static void verifyLink(String url) {
		try {
			URL link = new URL(url);
			HttpURLConnection httpConn = (HttpURLConnection) link.openConnection();
			httpConn.connect();
			int responseCode = httpConn.getResponseCode();
			if (responseCode >= 400) {
				System.out.println(url + " is a broken link.ResponseCode:-  " + responseCode);
			} else {
				System.out.println(url + " is valid.responseCode:- " + responseCode);
			}
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(url + " could not be checked.Error:-" + e.getMessage());

		}
		
	}

}

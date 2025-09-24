package com.spiceJet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpiceJetAutomation {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		ChromeOptions chromeOptions = new ChromeOptions();

		WebDriver w = new ChromeDriver(chromeOptions);
		chromeOptions.addArguments("--start-maximized");
		w.get("https://www.spicejet.com");
		WebDriverWait wait = new WebDriverWait(w, Duration.ofSeconds(30));
		By fromTextBoxLocator = By.xpath("//div[text()='From']/following-sibling::div/input");
		WebElement fromTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromTextBoxLocator));
		fromTextBox.sendKeys("Mum");
		
		By ToTextBoxLocator=By.xpath("//div[text()='To']/following-sibling::div/input");
		WebElement toTextBox=wait.until(ExpectedConditions.visibilityOfElementLocated(ToTextBoxLocator));
		toTextBox.sendKeys("Pun");
		
		
		By calendarLocator=By.xpath("//div[@data-testid='undefined-calendar-picker']");
		WebElement calendar=wait.until(ExpectedConditions.visibilityOfElementLocated(calendarLocator));
		
		
		By nextButtonLocator=By.xpath(".//*[local-name()='svg' and @data-testid='svg-img']");
		WebElement nextButton=calendar.findElement(nextButtonLocator);
		nextButton.click();
		
		LocalDate localDate=LocalDate.now();
		localDate=localDate.plusMonths(2);
		
		String month=localDate.getMonth().getDisplayName(TextStyle.FULL,Locale.ENGLISH);
		int year=localDate.getYear();
		
		Thread.sleep(5000);
		
		By monthCalendarLocator =By.xpath("//div[@data-testid=\"undefined-month-"+ month +"-"+ year + "\"]");
		WebElement monthCalendar=wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));
		By dateLocator=By.xpath("//div[text()='15']");
		monthCalendar.findElement(dateLocator).click();
		
		

	}

}

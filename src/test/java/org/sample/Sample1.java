package org.sample;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Sample1 extends BaseClass {
	public static void main(String[] args) {
		launchBrowser();
		loadUrl("https://adactinhotelapp.com/");
		maximize();
		WebElement username = driver.findElement(By.id("username"));
		toPass(username, "sandhiyasara03");

		WebElement password = driver.findElement(By.id("password"));
		toPass(password, "Saravanan@333");

		driver.findElement(By.id("login")).click();

		WebElement location = driver.findElement(By.id("location"));
		Select l = new Select(location);
		l.selectByVisibleText("New York");

		WebElement hotels = driver.findElement(By.id("hotels"));
		Select h = new Select(hotels);
		h.selectByVisibleText("Hotel Sunshine");

		WebElement roomtype = driver.findElement(By.id("room_type"));
		Select r = new Select(roomtype);
		r.selectByIndex(3);

		WebElement person = driver.findElement(By.xpath("//select[@id=\"room_nos\"]"));
		Select p = new Select(person);
		p.selectByVisibleText("2 - Two");

		WebElement adult = driver.findElement(By.id("adult_room"));
		Select a = new Select(adult);
		a.selectByVisibleText("1 - One");

		WebElement child = driver.findElement(By.id("child_room"));
		Select c = new Select(child);
		c.selectByVisibleText("1 - One");

		WebElement search = driver.findElement(By.name("Submit"));
		toClick(search);

		driver.findElement(By.id("radiobutton_0")).click();
		driver.findElement(By.id("continue")).click();

		WebElement firstname = driver.findElement(By.id("first_name"));
		toPass(firstname, "Sandhiya");

		WebElement lastname = driver.findElement(By.id("last_name"));
		toPass(lastname, "Saravanan");

		WebElement add = driver.findElement(By.id("address"));

		toPass(add, "chennai");

		WebElement creditcard = driver.findElement(By.id("cc_num"));
		toPass(creditcard, "98745624545612");

		WebElement cardType = driver.findElement(By.id("cc_type"));
		Select card = new Select(cardType);
		card.selectByVisibleText("Master Card");

		WebElement expmonth = driver.findElement(By.id("cc_exp_month"));
		Select expm = new Select(expmonth);
		expm.selectByVisibleText("May");

		WebElement expyear = driver.findElement(By.id("cc_exp_year"));
		Select expy = new Select(expyear);
		expy.selectByVisibleText("2026");

		WebElement cvvnum = driver.findElement(By.id("cc_cvv"));
		toPass(cvvnum, "3564542");

		driver.findElement(By.id("book_now")).click();

	}

}

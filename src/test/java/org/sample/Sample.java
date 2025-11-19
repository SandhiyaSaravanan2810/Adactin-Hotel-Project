package org.sample;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample extends BaseClass {
	public static void main(String[] args) {
		launchBrowser();
		loadUrl("https://adactinhotelapp.com/");
		maximize();
		driver.findElement(By.xpath("//a[text()=\"New User Register Here\"]")).click();
		WebElement username = driver.findElement(By.id("username"));
		toPass(username, "sandhiyasara03");
		WebElement password = driver.findElement(By.id("password"));
		toPass(password, "Sandhiya@123");
		WebElement rePassword = driver.findElement(By.id("re_password"));
		toPass(rePassword, "Sandhiya@123");
		WebElement fullName = driver.findElement(By.id("full_name"));
		toPass(fullName, "Sandhiya");
		WebElement email = driver.findElement(By.id("email_add"));
		toPass(email, "sandhiyasara03@gmail.com");
		driver.findElement(By.name("tnc_box")).click();
		driver.findElement(By.id("Submit")).click();

	}

}

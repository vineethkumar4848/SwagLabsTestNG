package SwagLabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class SauceDemo {
WebDriver driver;
@Test(priority = 1)
void OpenBrowser() {
	driver = new EdgeDriver();
	driver.manage().window().maximize();
}

@Test(priority = 2)
void LaunchApp() {
	driver.get("https://www.saucedemo.com/");
}

@Test(priority = 3)
void Login() {
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	driver.findElement(By.name("login-button")).click();
}

@Test(priority = 4)
void AddtoCart() {
	driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	driver.findElement(By.name("add-to-cart-sauce-labs-fleece-jacket")).click();
}

@Test(priority = 5)
void Remove() {
	driver.findElement(By.id("remove-sauce-labs-backpack")).click();
}

@Test(priority = 6)
void addcart() {
	driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)")).click();
}

@Test(priority = 7)
void viewcart() {
	driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
}

@Test(priority = 8)
void continueshopping() {
	driver.findElement(By.id("continue-shopping")).click();
}

@Test(priority = 9)
void view_cart() {
	driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
}

@Test(priority = 10)
void checkout() {
	driver.findElement(By.id("checkout")).click();
}

@Test(priority = 11)
void checkoutinformation() {
	driver.findElement(By.id("first-name")).sendKeys("VINEETH");
	driver.findElement(By.id("last-name")).sendKeys("KUMAR");
	driver.findElement(By.id("postal-code")).sendKeys("500079");
	driver.findElement(By.id("continue")).click();
}

@Test(priority = 12)
void overview() {
	driver.findElement(By.id("finish")).click();
}

@Test(priority = 13)
void checkoutcomplete() {
	driver.findElement(By.id("back-to-products")).click();
}
}

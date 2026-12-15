package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

	WebDriver driver;
	
	By dashboardHeading = By.xpath("//h6[text()='Dashboard']");
	By pimMenu  = By.xpath("//span[text()='PIM']");
	
	//logout
	By userDropdown = By.className("oxd-userdropdown-tab");
	By logoutLink = By.xpath("//a[normalize-space()='Logout']");
	
	 public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	    }
	 
	 public boolean isDashBoardDisplayed() {
		 return driver.findElement(dashboardHeading).isDisplayed();
	 }
	 
	 public void clickPIM(){
		 driver.findElement(pimMenu).click();
	 }
	 
	 //logout
	 
	 public void clickUserDropdown() {
		    driver.findElement(userDropdown).click();
		}

		public void clickLogout() {
		    driver.findElement(logoutLink).click();
		}
}

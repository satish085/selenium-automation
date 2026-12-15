package base;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

import org.junit.jupiter.api.extension.ExtendWith;
import listeners.TestListener;


  @ExtendWith(TestListener.class)
 public class BaseTest {

		protected WebDriver driver;
		
		public WebDriver getDriver() {
		    return driver;
		}
		
		@BeforeEach
		public void setUp(){
			
			 driver = DriverFactory.getDriver();
		}
		
		@AfterEach
		public void tearDown() {
			
			if(driver!=null) {
				    driver.quit();
			}
		}
		

	}



package partC;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Day26PriorityExecution24Dec
{
		@Test(priority = 3)
		
		public void amazon() {
			Reporter.log("amazon executed", true);
		}
		
		@Test(priority = -4)
		public void flipkart() {
			Reporter.log("Flipkart executed", true);
		}
		
		@Test
		public void Zomator() {
			Reporter.log("Zomatoe executed", true);
		}
		
	}



package partC;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Day27DependsOnMethod29Dec {
	
	@Test  //(enabled = false)
	public void addToCart() {
		Reporter.log("Created addToCart", true);
	}
	
	@Test(dependsOnMethods = "addToCart")   // dependency on addToCart
	public void updatecart() {
		Reporter.log("updateCart", true);
	}
	
	@Test(dependsOnMethods = "addToCart") // dependency on addToCart
		public void removecart() {
			Reporter.log("delete Cart", true);
		}
	}


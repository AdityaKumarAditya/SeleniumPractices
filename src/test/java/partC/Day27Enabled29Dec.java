package partC;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Day27Enabled29Dec {
	@Test
	public void a1() {
		Reporter.log("a1 done", true);
	}
	
	@Test(enabled = false)
	public void a2() {
		Reporter.log("a2 done", true);
	}
	
	@Test(enabled = true)
	public void a3() {
		Reporter.log("a3 done", true);
	}

}

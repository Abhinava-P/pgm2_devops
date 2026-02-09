package prg1_b1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {
	
	@Test
	public void testPass()
	{
		Assert.assertEquals(Result.display(55),"Pass");
	}
	@Test
	public void testFail()
	{
		Assert.assertEquals(Result.display(35),"Fail");
	}
	@Test
	public void testInvalid()
	{
		Assert.assertEquals(Result.display(-5),"Invalid");
	}

}

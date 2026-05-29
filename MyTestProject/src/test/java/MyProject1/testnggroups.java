package MyProject1;

import org.testng.*;
import org.testng.annotations.*;

public class testnggroups {

	@Test(groups="sanity1")
	public void test1()
	{
		System.out.println("sanity1");
		
	}
	@Test(groups="sanity2")
	public void test4()
	{
		System.out.println("sanity2");
		
	}
	@Test(groups="regression")
	public void test2()
	{
		System.out.println("regression");
	}
	@Test(groups="smoke")
	public void test3()
	{
		System.out.println("smoke");
	}
	
	@Test(enabled=false)
	public void test5()
	{
		System.out.println("disabled test");
	}
}

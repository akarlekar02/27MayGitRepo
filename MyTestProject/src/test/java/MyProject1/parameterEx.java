package MyProject1;
import org.testng.*;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class parameterEx {


	
	@Test
	@Parameters({"a","b","c"})
	
	public void Add(int x, int y, int z)
	{
		int add=x+y+z;
		System.out.println(add);
	}
}

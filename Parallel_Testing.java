import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Parallel_Testing {
@Test
	public void demo() {
		// TODO Auto-generated method stub
System.out.println("Hi");
	}
@BeforeMethod
public void demo1() {
	System.out.println("Before");
}
@AfterMethod
public void demo2() {
	System.out.println("After");
}
@BeforeSuite
public void demo5() {
	System.out.println("Suit");
}
}

package testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

public class NewTest {
 @BeforeClass 
 public void f() {
 }
  @Test
  @Parameters({"browser","URL"})
  public void Setup(@Optional("chrome")String browser1,String url) {
      System.out.println("Browser:"+browser1);
      System.out.println("AUT Link: "+url);     
  }
  
}

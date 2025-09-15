package testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class DataProvider {
  @Test(dataProvider="credentials")
  public void f(String us,String pass) {
	  System.out.println(us);
	  System.out.println(pass);
  }
  
@org.testng.annotations.DataProvider(name="credentials")
  public Object[][] getdata(){
	  Object[][] data = new Object[3][2];
	  data[0][0]= "donhere";
	  data[0][1]= "don@123";
	  
	  data[1][0]="Donhere";
	  data[1][1]= "don@123";
	  
	  data[2][0]="Donhere1";
	  data[2][1]= "don@123";
	
	  return data;
  }

}

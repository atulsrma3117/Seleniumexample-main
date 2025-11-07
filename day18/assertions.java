package day18;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import day12.newtablink;


public class assertions {
  @Test
  public void title() {
	  String ecptitle="PPP";
	  String act="PPP";
	  Assert.assertEquals(ecptitle, act);
	  
	  if(ecptitle.equals(act)) {
		  System.out.println("passed");
		  Assert.assertTrue(true);
		  
	  }else {
		  System.out.println("failed");
		  Assert.assertTrue(false);

	  }
	    }
  @Test
  void hardassertion() {
	  System.out.println("one");
	  System.out.println("two");
	  Assert.assertEquals(1, 1);
	  System.out.println("three");
	  System.out.println("four");

  }
  @Test
  void softassertion() {
	  System.out.println("one");
	  System.out.println("two");
SoftAssert sa = new SoftAssert();
sa.assertEquals(1, 1);
	  System.out.println("three");
	  System.out.println("four");
sa.assertAll();
  }
}

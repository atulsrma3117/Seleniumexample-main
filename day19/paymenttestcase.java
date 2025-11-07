package day19;

import org.testng.annotations.Test;

public class paymenttestcase {
	  @Test (priority = 1,groups = {"regression","Sanity"})
	  public void paymentbyfacebook() {
		  System.out.println(" paymentbyfacebook");
	  }
	  @Test(priority = 2,groups = {"regression","Sanity"})
	  public void  paymentbyemail() {
		  System.out.println(" paymentbyemail");
	  }
	  @Test(priority = 3,groups = {"regression","Sanity"})
	  public void  paymentbyphonenumber() {
		  System.out.println(" paymentbyphonenumber");
	  }
}

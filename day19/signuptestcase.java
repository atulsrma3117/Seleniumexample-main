package day19;

import org.testng.annotations.Test;

public class signuptestcase {
  
  @Test (priority = 1,groups = {"regression"})
  public void Signbyfacebook() {
	  System.out.println("Signbyfacebook");
  }
  @Test(priority = 2,groups = {"regression"})
  public void Signbyemail() {
	  System.out.println("Signbyemail");
  }
  @Test(priority = 3,groups = {"regression"})
  public void Signbyphonenumber() {
	  System.out.println("Signbyphonenumber");
  }
}

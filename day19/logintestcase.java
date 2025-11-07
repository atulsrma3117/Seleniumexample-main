package day19;

import org.testng.annotations.Test;

public class logintestcase {
  @Test (priority = 1,groups = {"Sanity"})
  public void loginbyfacebook() {
	  System.out.println("loginbyfacebook");
  }
  @Test(priority = 2,groups = {"Sanity"})
  public void loginbyemail() {
	  System.out.println("loginbyemail");
  }
  @Test(priority = 3,groups = {"Sanity"})
  public void loginbyphonenumber() {
	  System.out.println("loginbyphonenumber");
  }
}

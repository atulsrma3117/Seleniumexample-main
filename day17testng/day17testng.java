package day17testng;
import java.awt.desktop.OpenFilesEvent;

import org.testng.annotations.Test;

/*Open app
log in
logout
*/

public class day17testng {
@Test(priority = 1)
void openapp() {
	System.out.println("Open app");
}
@Test
	void login() {
		System.out.println("logout");
	}
	@Test
	void logout() {
		System.out.println("login");
	}
	
}

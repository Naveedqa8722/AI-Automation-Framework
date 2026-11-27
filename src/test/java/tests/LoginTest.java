package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.AssignmentPage;
import pages.ExcelUtil;
import pages.LoginPage;

public class LoginTest extends BaseClass {

	@DataProvider(name = "loginData")
	public Object[][] loginData() {
		return ExcelUtil.getData("src/test/resources/testdata/LoginData.xlsx", "Login");
	}

	@Test(dataProvider = "loginData")
	public void verifyLogin(String user, String pass) {
		LoginPage login = new LoginPage(getDriver());
		login.login(user, pass);

		AssignmentPage assignmentPage = new AssignmentPage(getDriver());
		assignmentPage.scrollToBottom();
	}
}
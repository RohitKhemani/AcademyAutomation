package stepDefinitions;

import org.base.setup.BrowserLaunch;

import io.cucumber.java.en.Given;

public class LoginPageSteps {
	
    @Given("the user able to access the url")
    public void the_user_able_to_access_the_url() {
    	
    	try {
			BrowserLaunch.initLaunch();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	
    }	

}

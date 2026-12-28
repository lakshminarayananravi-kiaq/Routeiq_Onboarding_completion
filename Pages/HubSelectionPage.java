package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilities.Elementutils;

public class HubSelectionPage {
	
	
	private WebDriver driver;
	private Elementutils utils;
	
	//Locators
	private By pageHeading=By.xpath("//*[contains(text(),'Select operational hub')]");
	private By launchButton=By.xpath("//button[contains(.,'Launch Operations Dashboard')]");
	private By noHubsMessage = By.xpath("//p[contains(text(),'Available in this Organization')]");
	private By backToLoginButton=By.xpath("//button[text()='Back to Login']");
	
	private By primaryBadge=By.xpath("//span[text()='PRIMARY']");
	private By firstHubRadio=By.xpath("(//input[@type='radio'])[1]");
	
	private By signedOutLink=By.xpath("//button[text()='Signed out']");
	private By allHubRadios=By.xpath("//input[@type='radio']");
	
	
	
	
	
	
	//constructor
	public HubSelectionPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//pagecheck
	
	public boolean isHubPageDisplayed() {
		try {
			utils.waitForUrlContains("/auth/selecthub");
			return utils.isDisplayed(pageHeading);
		}catch(Exception e) {
			return false;
		}
	}
	
	public boolean isNoHubsMessageDisplayed() {
		return utils.isDisplayed(noHubsMessage);

	}
	
	//Actions
	public void selectHub(String hubName) {
		By huboption=By.xpath("//*[contains(text(),'" + hubName + "')]");
		utils.click(huboption);
	}
	
	public void clickLaunchDashboard() {
		utils.click(launchButton);
	}
	
	public String getCurrentUrl() {
		return utils.getCurrentUrl();
	}
	
	public Loginpage clickBackToLogin() {
		utils.click(backToLoginButton);
		return new Loginpage(driver);

	}
	
	public boolean isPrimaryBadgeDisplayed() {
		return utils.isDisplayed(primaryBadge);
		
	}
	
	public boolean isPrimaryHubSelected() {
		return utils.waitForPresence(firstHubRadio).isSelected();

	}
	
	public Loginpage clickSignedOut() {
		utils.click(signedOutLink);
		return new Loginpage(driver);

	}
	
	public void clickBrowserBack() {
		utils.browserBack();

	}
	
	
	public void refreshPage() {
		utils.refreshPage();

	}
	
	public int getSelectedHubCount() {
		utils.waitForPresence(allHubRadios);
		
		int count=0;
		for(WebElement radio : driver.findElements(allHubRadios)) {
			if(radio.isSelected()) {
				count++;
			}
		}
		return count;
	}
	
	

	
}

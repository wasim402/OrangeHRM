package com.orangehrm.actiondriver;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions actions;

	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.actions = new Actions(driver);
	}

	// 1. Click
	public void click(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
		} catch (Exception e) {
			throw new RuntimeException("Unable to click: " + e.getMessage());
		}
	}

	// 2. SendKeys
	public void type(WebElement element, String text) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			element.sendKeys(text);
		} catch (Exception e) {
			throw new RuntimeException("Unable to type: " + e.getMessage());
		}
	}

	// 3. Get Text
	public String getText(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			return element.getText();
		} catch (Exception e) {
			throw new RuntimeException("Unable to get text: " + e.getMessage());
		}
	}

	// 4. Mouse Hover
	public void mouseHover(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			actions.moveToElement(element).perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to hover: " + e.getMessage());
		}
	}

	// 5. Move to Element & Click
	public void moveToElementAndClick(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			actions.moveToElement(element).click().perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to move & click: " + e.getMessage());
		}
	}

	// 6. Double Click
	public void doubleClick(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			actions.doubleClick(element).perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to double click: " + e.getMessage());
		}
	}

	// 7. Right Click
	public void rightClick(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			actions.contextClick(element).perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to right click: " + e.getMessage());
		}
	}

	// 8. Drag & Drop
	public void dragAndDrop(WebElement source, WebElement target) {
		try {
			actions.dragAndDrop(source, target).perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to drag and drop: " + e.getMessage());
		}
	}

	// 9. Select from Dropdown by Visible Text
	public void selectByVisibleText(WebElement element, String text) {
		try {
			org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(element);
			select.selectByVisibleText(text);
		} catch (Exception e) {
			throw new RuntimeException("Unable to select value: " + e.getMessage());
		}
	}

	// 10. Scroll to Element
	public void scrollToElement(WebElement element) {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			throw new RuntimeException("Unable to scroll: " + e.getMessage());
		}
	}

	// 11. Scroll using pixel
	public void scrollByPixel(int x, int y) {
		try {
			((JavascriptExecutor) driver).executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
		} catch (Exception e) {
			throw new RuntimeException("Unable to scroll by pixel: " + e.getMessage());
		}
	}

	// 12. Wait for element visibility
	public WebElement waitForVisibility(WebElement element) {
		try {
			return wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			throw new RuntimeException("Element not visible: " + e.getMessage());
		}
	}

	// 13. Wait for element clickable
	public WebElement waitForClickable(WebElement element) {
		try {
			return wait.until(ExpectedConditions.elementToBeClickable(element));
		} catch (Exception e) {
			throw new RuntimeException("Element not clickable: " + e.getMessage());
		}
	}

	// 14. JS Click
	public void jsClick(WebElement element) {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			throw new RuntimeException("Unable to JS click: " + e.getMessage());
		}
	}

	// 15. Get Attribute
	public String getAttribute(WebElement element, String attribute) {
		try {
			return element.getAttribute(attribute);
		} catch (Exception e) {
			throw new RuntimeException("Unable to get attribute: " + e.getMessage());
		}
	}

	// 16. Check if element is displayed
	public boolean isDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// 17. Clear field
	public void clear(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
		} catch (Exception e) {
			throw new RuntimeException("Unable to clear field: " + e.getMessage());
		}
	}

	// 18. Switch to Frame by Element
	public void switchToFrame(WebElement element) {
		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
		} catch (Exception e) {
			throw new RuntimeException("Unable to switch to frame: " + e.getMessage());
		}
	}

	// 19. Switch to default content
	public void switchToDefault() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			throw new RuntimeException("Unable to switch to default content: " + e.getMessage());
		}
	}

	// 20. Accept Alert
	public void acceptAlert() {
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			throw new RuntimeException("Unable to accept alert: " + e.getMessage());
		}
	}

	// 21. Dismiss Alert
	public void dismissAlert() {
		try {
			driver.switchTo().alert().dismiss();
		} catch (Exception e) {
			throw new RuntimeException("Unable to dismiss alert: " + e.getMessage());
		}
	}

	// 22. Get Alert Text
	public String getAlertText() {
		try {
			return driver.switchTo().alert().getText();
		} catch (Exception e) {
			throw new RuntimeException("Unable to get alert text: " + e.getMessage());
		}
	}

}

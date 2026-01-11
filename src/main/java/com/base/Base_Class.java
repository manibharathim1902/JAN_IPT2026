package com.base;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_Class {
	
public static  WebDriver driver;
	
	protected static WebDriver launchBrowser(String browserName) {
		try {
			if(browserName.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			}else if(browserName.equalsIgnoreCase("firefox")){
				driver = new FirefoxDriver();
			}else if(browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
			}
			driver.manage().window().maximize();
		
		} catch (Exception e) {
			Assert.fail("ERROR OCCURED : LAUNCH BROWSER");	
		}
		return driver;
	}	
	protected static void lauchUrl(String url) {
		try {
			driver.get(url);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING URL LAUNCH");        }		
		}
	
	   protected static void passInput(WebElement element, String  value) {
		   try {
			   element.sendKeys(value);
		   }catch (Exception e) {
			   Assert.fail("ERROR : OCCURE DURING VALUE PASSING");
		   }
	}
	   protected static void clickOnElement(WebElement element) {
		   try {
			   element.click();
		   }catch (Exception e) {
			   System.out.println(e);
			   Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");  
		   }
		   
	   }
	   protected static void browserTermination() {
		   try {
			   driver.quit();
		   }catch (Exception e) {
			   Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATION");        }
		   }
	   protected static void selectOptions(WebElement element, String type, String value) {
		   try {
			   Select select = new Select(element);
				 if (type.equalsIgnoreCase("text")) {
					select.deselectByVisibleText(value);					   
			  }else if (type.equalsIgnoreCase("index")) {
				  select.selectByIndex(Integer.parseInt(value));				   
			  }else if (type.equalsIgnoreCase("value")) {
				  select.selectByValue(value);
			   }
		   }catch (Exception e) {
			   Assert.fail("ERROR : OCCURE DURING VALUE SELECTION");         }
		  }
	   protected static void windowHandle (int num) {
		   try {
		   List<String> allWindow = new ArrayList<>(driver.getWindowHandles()); 
		   driver. switchTo().window(allWindow.get(num));
		   }catch(Exception e) {
		   Assert.fail("ERROR OCCURED : WINDOW HANDLE");
			   
		   }
			   
		}
        protected static void navigateTo() {
            	
           try {
               driver.navigate().to("https://www.google.com/");
              }
              catch(Exception e) {
            	 Assert.fail("ERROR : OCCURE DURING NAVIGATE TO");          		
              }
         }
            
         protected static void forward() {
            	
            try {
            	 driver.navigate().forward();
            }catch (Exception e) {
            	Assert.fail("ERROR : OCCURED FORWARD");
            }
            
         }
         protected static void backward() {
        	 
        	 try {
            	 driver.navigate().back();
            	}
             catch(Exception e) {
            		Assert.fail("ERROR : OCCURED BACKWARD");
             }
          } 
          protected static void acceptAlert() {
             try {
            	  Alert alert = driver.switchTo().alert();
            	  alert.accept();  //ok
            }catch(Exception e) {
            	  Assert.fail("ERROR: UNABLE TO ACCEPT ALERT");
               }
           }
           protected static void dragAndDrop(WebElement source, WebElement target) {
               try {
            	   Actions dd = new Actions(driver);
            	   dd.dragAndDrop(source, target).build().perform();          		
              }catch (Exception e) {
            		Assert.fail("ERROR : UNABLE TO DRAG AND DROP");
              }
          }
           protected static void scrollUp(int range) {
        	   try {
        		   JavascriptExecutor js = (JavascriptExecutor)driver;
        		   js.executeScript("window.scrollBy(0,-range);" );
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURE: SCROLL UP");
        	   }            		   
        	   } 
           protected static void scrollDown(int range) {
        	   try {
        		   JavascriptExecutor js = (JavascriptExecutor)driver;
        		   js.executeScript("window.scrollBy(0,+range); ");
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURE : SCROLL DOWN");
        	   }
           }
           protected static void screenshot() {
        	   try {
        		   Date currentdate = new Date();
        		   String replace = currentdate.toString().replace(" : ","_").replace(" : ","_");
        		   File ts = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        		   FileHandler.copy(ts, new File(".//Screenshots"+replace+".png"));
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURED : SCREEN SHOT");
        	   }
           }
           
           protected static void takeScreenshot(String filePath) {
          	 try {
                   File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                   File destFile = new File(filePath);
                   FileHandler.copy(srcFile, destFile);

               } catch (Exception e) {
                   Assert.fail("ERROR:OCCURED DURING SCREENSHOT");
               }
           }
           protected static void implicitWait(int seconds) {
        	   try {
        		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        	   }catch(Exception e) {
        		   Assert.fail("ERROR : OCCURE IMPLICIWAIT");
        	   }
           }
//           protected static void explicitWait(WebElement element ,String input, int seconds) {
//       	   try {
//        		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
//        		   if(input.equalsIgnoreCase("visibilityof")) {
//        			   wait.until(ExpectedConditions.visibilityOf(element));
//        		   }
//        		   else if(input.equalsIgnoreCase("Invisibilityof")) {
//        		   wait.until(ExpectedConditions.invisibilityOf(element));
//        	   }
//        	   else if(input.equalsIgnoreCase("AlertIsPresent")) {
//        		   wait.until(ExpectedConditions.alertIsPresent());
//        	   }
//        	   else if(input.equalsIgnoreCase("ElementIsClickable")) {
//        		   wait.until(ExpectedConditions.elementToBeClickable(element));
//        	   }
//           }catch(Exception e) {
//        	   Assert.fail("ERROR : OCCURE EXPLICIT WAIT");
//           }
//
//           }
           protected static void setExplicitWait(WebElement element, long seconds) {
               try {
                   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
                   wait.until(ExpectedConditions.visibilityOf(element));
               } catch (Exception e) {
                   Assert.fail("ERROR:OCCURED DURING EXPLICIT WAIT");
               }
           }
           protected static void getText(WebElement element) {
   			try {
   				String text = element.getText();
   				System.out.println(text);
   			}catch(Exception e) {
   				Assert.fail("ERROR OCCURED : GET TEXT");
   			}
   		}
           protected static void currentUrl() {
        	   try {
        	   String title = driver.getCurrentUrl();
        	   
        	   System.out.println(title);
        	   }catch(Exception e) {
        	   Assert. fail("ERROR OCCURED : CURRENT URL");
        	   }
           }
           
           protected static void clickByJS(WebElement element) {
        	   try {
        		   JavascriptExecutor js = (JavascriptExecutor)driver;
        		   js.executeScript("argument[0].click();", element);       		   
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURED : CLICK BY JAVASCRIPT");
        	   }
           }
           
           protected static void mouseRightClickOnElement(WebElement element) {
        	   try {
        		   Actions act = new Actions(driver);
        		   act.contextClick(element).perform();
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURED : MOUSE RIGHT CLICK");
        	   }
           }
           
           protected static void mouseClickOnElement(WebElement element) {
        	   try {
        		   Actions act = new Actions(driver);
        		   act.click(element).perform();
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURED : MOUSE CLICK");
        	   }
           }
           protected static void alertText() {
        	   try {
        		   Alert alert = driver.switchTo().alert();
        		   String text = alert.getText();
        		   System.out.println(text);
        	   }catch(Exception e) {
        		   Assert.fail("ERROR OCCURED : ALERT TEXT");
        	   }
           }
           protected static void getAlertText() {
       	    try {
       	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

       	        String alertText = alert.getText();
       	        System.out.println("Alert Text: " + alertText);

       	    } catch (Exception e) {
       	        Assert.fail("ERROR: OCCURED DURING GETTING ALERT TEXT");
       	    }
       	}
           protected static void handleAlert(String type) {
       		try{
       			Alert alert = driver.switchTo().alert();
       			if(type.equalsIgnoreCase("accept")) {
       				alert.accept();
       			}else if (type.equalsIgnoreCase("dismiss")) {
       				alert.dismiss();
       			}
       		}catch(Exception e) {
       			Assert.fail("ERROR: OCCURED DURING ALERT");
       		}
       	}
           
}

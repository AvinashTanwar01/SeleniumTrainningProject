package StepsFile;

import ExcelRead.BaseMethod;
import ExcelRead.ExcelReading;
import io.cucumber.java.en.*;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Reporter;

public class StepsDefine {

    ExcelReading excel = new ExcelReading();
    BaseMethod bm;
    public StepsDefine() {
        bm = new BaseMethod();
    }
    

    @Given("User is on signup page")
    public void openSignup() {
        bm.openSignup();
    }

    @Given("User has entered registration fields")
    public void registrationFields() throws Exception {
        List<String> data = excel.excelRead();

        for (int i = 0; i + 1 < data.size(); i += 2) {
            String name  = data.get(i);
            String email = data.get(i + 1);
            System.out.println("Running user: " + name + " / " + email);
            bm.openSignup();
            bm.enterName(name);
            bm.enterEmail(email);
            bm.takeSS("Avi");
            bm.clickCaptcha();
            Thread.sleep(60000);
            bm.clickContinue();
            
            
            
 
      
        }
        bm.takeSS("Tanwar");



    }

    @And("user checks captcha")
    public void captcha() throws InterruptedException {
        bm.clickCaptcha();
        Thread.sleep(60000);
    }

    @And("user clicks continue")
    public void clickContinue() throws IOException {
        bm.clickContinue();
        bm.takeSS("Avinash");
    }

    @And("user enters password")
    public void enterPassword() {
        bm.enterPassword("Goodluck@1");
    }

    @And("user clicks Signup")
    public void doSignup() {
        bm.clickSignup();
    }

    @Then("user sees My Account")
    public void verifyAccount() {
        Boolean visible = bm.checkMyAccount().isDisplayed();
        String text = bm.checkMyAccount().getText();
        
        System.out.println("Result: " + (visible ? "PASS" : "FAIL"));
        Reporter.log(text);
    }
    }

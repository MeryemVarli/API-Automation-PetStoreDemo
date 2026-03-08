package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import java.lang.reflect.Method;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class ApiTestBase {


 public ExtentReports extent;
 public ExtentTest test;


 @BeforeTest
    public void setUpExtent(){ extent=ExtentManager.getInstance();}


 @BeforeMethod
    public void createTest(Method method){ test=extent.createTest(method.getName());}


 @AfterTest
    public void finalizeExtent(){ ExtentManager.flush(); } //flush writes everything to the html file




}

package GenericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersImplements implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		 String methodname = result.getMethod().getMethodName();
		 System.out.println(methodname+"....started");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		 String methodname = result.getMethod().getMethodName();
		 System.out.println(methodname+"....pass");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		 String methodname = result.getMethod().getMethodName();
		 System.out.println(methodname+"....fail");
		 JavaUtility jutil=new JavaUtility();
		 WebDriverUtility wbu=new WebDriverUtility();
		 String Screenshotname = methodname+" "+jutil.toGenerateSystemDate();
		 try {
			wbu.toTakeScreenshot(BaseClass.sDriver, Screenshotname);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 String methodname = result.getMethod().getMethodName();
		 System.out.println(methodname+"....skipped");
		

	}

	@Override
	public void onStart(ITestContext context) {
		 System.out.println("....Suit Execution Started....");		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("....suite execution finished....");
		
	}

}

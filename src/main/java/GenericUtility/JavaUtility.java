package GenericUtility;

import java.util.Date;
import java.util.Random;
/*
 * This class consist of java realted method
 */
public class JavaUtility {
	/*
	 * This method is used to generate the random number
	 */
	public int togenerateRandomNum()
	{
		Random ran=new Random();
		int Value = ran.nextInt(1000);
		return Value;
	}
	public String toGenerateSystemDate()
	{
		Date d=new Date();
		String date[]=d.toString().split(" ");
		String day = date[0];
		String month = date[1];
		String date1 = date[2];
		String time = date[3].replace(":", "-");
		String year = date[5];
		String finaldate = date+" "+month+" "+date1+" "+time+" "+year;
		return finaldate;
	}
	}


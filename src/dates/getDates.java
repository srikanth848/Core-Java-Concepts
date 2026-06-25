package dates;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/*
 * Date is a pre-defined class in Java Utility package
 */

public class getDates {
	
	public static void main(String[] args) {
		
		Date dt = new Date();
		
		// used for setting up the required date format
		DateFormat df1 = new SimpleDateFormat("dd/MMMM/yyyy");
		DateFormat df2 = new SimpleDateFormat("ddMMyyyy_hhmmss");
		
		System.out.println(dt.toString());
		
		// loading date into Date formatter
		System.out.println(df1.format(dt));
		
		Calendar cd = Calendar.getInstance();
		System.out.println(cd.getTime());
		
		// loading calendar into Date Formatter
		System.out.println(df2.format(cd.getTime()));
		
		// getting day
		System.out.println(cd.get(Calendar.DAY_OF_MONTH)); // current day in month
		System.out.println(cd.get(Calendar.DAY_OF_WEEK)); // Week starts from Sunday --> based on this
		System.out.println(cd.get(Calendar.DAY_OF_WEEK_IN_MONTH)); // current day week in that month
		System.out.println(cd.get(Calendar.DAY_OF_YEAR)); // current day in overall year
		
		
		// setting specific month
		cd.set(Calendar.MONTH, 1);
		System.out.println(df1.format(cd.getTime()));
		
		// setting specific day
		// 0 ==> last day of the past month
		cd.set(Calendar.DATE, 0);
		System.out.println(df2.format(cd.getTime()));
		
		// setting specific year
		cd.set(Calendar.YEAR, 2023);
		System.out.println(df2.format(cd.getTime()));
		
		// getting day name
		SimpleDateFormat sdf = new SimpleDateFormat("EEEE");
		cd.set(2026, Calendar.JANUARY, 04);
		System.out.println(sdf.format(cd.getTime()));
		
		
		
	}

}

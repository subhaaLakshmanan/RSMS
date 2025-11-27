package com.ridsys.rsms.comm;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Component;

import java.util.GregorianCalendar;
import java.util.List;

@Component
public class Dateformat {

	static SimpleDateFormat sm = new SimpleDateFormat("yyyy-MM-dd");

	public static String getCurrentDatetime() {

		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

	}

	public static int get_No_Of_Days(String currentdate, String log_date) throws ParseException {
		int days = 0;
		try {
			if (log_date != null) {
//                SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
//                Date df = sd.parse(log_date);
//                SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd");
//                String logdate = sd1.format(df);
//                System.out.println("fortcurrentdate:" + currentdate + "logdate:" + logdate);
				SimpleDateFormat myFormat = new SimpleDateFormat("yyyy-MM-dd");
				Date date1 = myFormat.parse(currentdate);
				Date date2 = myFormat.parse(log_date);
				long diff = date1.getTime() - date2.getTime();
				float dayss = (diff / (1000 * 60 * 60 * 24));
				days = Math.round(dayss);
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return days > 0 ? days : 0;
	}

	public static String getDate() {
		String string = "";
		try {
			Date date = new Date();
			SimpleDateFormat formats = new SimpleDateFormat("dd/MM/yyyy");
			string = formats.format(date);
		} catch (Exception e) {
			System.out.println("general.General.date() exception : " + e.getMessage());
		}
		return string;
	}

	public static String getCurrentyearStartdate() {
		String yearStart = "";
		try {
			yearStart = LocalDate.now().withDayOfYear(1).toString();
		} catch (Exception e) {
			System.out.println("Excetpion in getCurrentyearStartdate : " + e.getMessage());
		}
		return yearStart;
	}

	public static String getCurrentyearEnddate()
	{
		String enddate="";
		try
		{
			int cyear=get_cur_year();
			String year = String.valueOf(cyear);
			Calendar calendar = Calendar.getInstance();
			calendar.set(Calendar.YEAR, Integer.parseInt(year));
			calendar.set(Calendar.MONTH, Calendar.DECEMBER);
			calendar.set(Calendar.DAY_OF_MONTH, 31);

			Date date = calendar.getTime();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			enddate = sdf.format(date);
			System.out.println("yearendate:"+enddate);
		}
		catch(Exception e)
		{
			System.out.println("Exception in getcurrentyearenddate:"+e.getMessage());
		}
		return enddate;
	}
	
	
	
	public static int get_cur_year() {
		int month = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			month = cal.get(Calendar.YEAR);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return month;
	}

	public static int get_cur_day() {
		int month = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			month = cal.get(Calendar.DAY_OF_MONTH);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return month;
	}

	public static String getmonth1(int month) {
		if (month == 1) {
			return "Jan";
		} else if (month == 2) {
			return "Feb";
		} else if (month == 3) {
			return "March";
		} else if (month == 4) {
			return "April";
		} else if (month == 5) {
			return "May";
		} else if (month == 6) {
			return "June";
		} else if (month == 7) {
			return "July";
		} else if (month == 8) {
			return "Aug";
		} else if (month == 9) {
			return "Sep";
		} else if (month == 10) {
			return "Oct";
		} else if (month == 11) {
			return "Nov";
		} else if (month == 12) {
			return "Dec";
		} else {
			return "-";
		}
	}

	public static String getTodayDate() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
		return currentDate;
	}

	public static int getduemonth() {
		int month = 0;
		try {
			String m = new SimpleDateFormat("MM").format(Calendar.getInstance().getTime());
			month = Integer.valueOf(m);
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return month;
	}

	public static int getdueyear() {
		int year = 0;
		try {
			String y = new SimpleDateFormat("yyyy").format(Calendar.getInstance().getTime());
			year = Integer.valueOf(y);
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return year;
	}

	public static String get_tommorrow() {
		String date = "";
		try {

			Calendar c = Calendar.getInstance();

			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");// HH:mm:ss");
//	            String reg_date = df.format(c.getTime());
			c.add(Calendar.DATE, 1); // number of days to add
			String end_date = df.format(c.getTime());
			date = end_date;
		} catch (Exception e) {
		}
		return date;
	}

	public static int Getyear1(String fdate) throws ParseException {
		int year = 0;
		try {

			if (fdate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date df = sd.parse(fdate);
				SimpleDateFormat sd1 = new SimpleDateFormat("yyyy");
				String f_date = sd1.format(df);
				year = Integer.parseInt(f_date);

			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return year;
	}

	public static int GetMonth1(String Expirydate) {
		int month = 0;
		try {
			if (Expirydate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date df = sd.parse(Expirydate);
				SimpleDateFormat sd1 = new SimpleDateFormat("MM");
				String f_date = sd1.format(df);
				month = Integer.parseInt(f_date);

			}

		} catch (Exception e) {
			System.out.println("Exception In GetMonth Method In TELECAST API : " + e.getMessage());
		}
		return month;
	}

	public static String getcurrentdatesnew() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(date);
		return currentDate;
	}

	public static List<String> yearlist = new ArrayList<String>();

	public static List<String> getyeaList() {

		yearlist = new ArrayList<>();
		String y = new SimpleDateFormat("yyyy").format(Calendar.getInstance().getTime());

		int k = Integer.valueOf(y);
		for (int i = 2012; i <= k; i++) {
			yearlist.add(String.valueOf(i));
		}
		return yearlist;

	}

	public static int GetDay1(String Expirydate) {
		int day = 0;
		try {
			if (Expirydate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date df = sd.parse(Expirydate);
				SimpleDateFormat sd1 = new SimpleDateFormat("dd");
				String f_date = sd1.format(df);
				day = Integer.parseInt(f_date);

			}

		} catch (Exception e) {
			System.out.println("Exception In GetDay Method In TELECAST API : " + e.getMessage());
		}
		return day;
	}

	public static Date getcurrentdate() {
		Date datedate = new Date();
		try {

			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date d = new Date(System.currentTimeMillis());
			String stringdate = dateFormat.format(d);
			datedate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(stringdate);
			System.out.println("date:" + datedate);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return datedate;
	}

	public static boolean is_not_expierd(String expiry_date) { // previousdate
		boolean result = false;
		try {
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date ex_date = sd.parse(expiry_date);

			Date curdate = sd.parse(Dateformat.getCurrentDatetime());

			if (ex_date.after(curdate)) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception c28" + e.getMessage());
		}
//	          System.out.println("result: c28" + result);
		return result;
	}

	// viewable dates
	public static String getExpiryDateUsingViewableDays(int days) {
		String expiryDate = "";
		try {
			Date d = new Date();
			Calendar calendar = new GregorianCalendar(/* remember about timezone! */);
			calendar.setTime(d);
			calendar.add(Calendar.DATE, days);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

			expiryDate = sdf.format(calendar.getTime()) + " 23:59:59";
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return expiryDate;
	}

	public static List<String> getLastFourMonths() {
		List<String> lastFourMonths = new ArrayList<>();
		try {
			Calendar calendar = Calendar.getInstance();
			SimpleDateFormat sdf = new SimpleDateFormat("MM"); // MM format for month

			// Go back 3 months from current month to get last 4 months
			calendar.add(Calendar.MONTH, -3);

			for (int i = 0; i < 4; i++) {
				lastFourMonths.add(sdf.format(calendar.getTime()));
				calendar.add(Calendar.MONTH, 1);
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return lastFourMonths;
	}

//	public static String expiration(int adddays) {
//
//		return LocalDate.now().plusDays(adddays - 1).format(DateTimeFormatter.ofPattern("dd MMM yyyy")) + " 23:59:59";
//
//	}
//
//	public static String expiryDate(int adddays) {
//
//		return LocalDate.now().plusDays(adddays - 1).toString() + " 23:59:59";
//
//	}
//
//	public static String ddmmyyyy(String date) {
//
//		return LocalDate.parse(date).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//
//	}
//	
//	public static String date1(String date) {
//
//		return LocalDate.parse(date).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//
//	}
//	
//	
//
//	public static String ddmmyyyyHHmmss(String date) {
//
//		return LocalDate.parse(date).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//
//	}
	public static int DifferentBetweenTwoDates(String firstDate, String secondDate) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate startDate = LocalDate.parse(firstDate, formatter);
		LocalDate endDate = LocalDate.parse(secondDate, formatter);
		long days = ChronoUnit.DAYS.between(startDate, endDate);
		return (int) days;
	}

	public static String todayDate() {
		Date date = new Date();
		return sm.format(date);
	}

	public static String yesterday() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -1);
		return sm.format(cal.getTime());
	}

	public static String tomorrow() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, 1);
		return sm.format(cal.getTime());
	}

	public static String weekEnd() {
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
		cal.add(Calendar.DATE, 6); // add 6 days after Monday
		java.util.Date currentWeekEnd = cal.getTime();
		return sm.format(currentWeekEnd);
	}

	public static String weekfirst() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, -7);
		java.util.Date currentWeekstart = cal.getTime();
		return sm.format(currentWeekstart);
	}

	public static String weeklast() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DATE, 7);
		java.util.Date currentWeekstart = cal.getTime();
		return sm.format(currentWeekstart);
	}

	public static String monthStart() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, -1);
		cal.set(Calendar.DATE, cal.getActualMinimum(Calendar.DAY_OF_MONTH));
		Date monthFirstDay = cal.getTime();
		return sm.format(monthFirstDay);

	}

	public static String montEnd() {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, -1);
		cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		Date monthLastDay = cal.getTime();
		return sm.format(monthLastDay);
	}

	public static String timeCalculate(String dateStart) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String dateStop = getCurrentDatetime();

		Date d1 = null;
		Date d2 = null;
		try {
			d1 = format.parse(dateStart);
			d2 = format.parse(dateStop);
		} catch (Exception e) {
			e.printStackTrace();
		}

		long diff = d2.getTime() - d1.getTime();
		long diffSeconds = diff / 1000;
		long diffMinutes = diff / (60 * 1000);
		long diffHours = diff / (60 * 60 * 1000);
		int diffInDays = (int) ((d2.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24));

		if (diffInDays > 0) {
			return diffInDays + " Days";

		} else if (diffHours > 0) {
			return diffHours + " Hours";

		} else if (diffMinutes > 0) {
			return diffMinutes + " Minutes";

		} else if (diffSeconds > 0) {
			return diffSeconds + " Seconds";

		}
		return null;
	}

	public static String getNextDay(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DATE, 1);
		return sm.format(cal.getTime()) + " 00:00:00";
	}

	public static String formatdatetodmy(Date date) {
		String result = "";
		try {
			DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy", Locale.US);
			Date res = (Date) formatter.parse(date.toString());
			SimpleDateFormat formats = new SimpleDateFormat("dd-MM-yyyy");
			result = formats.format(res);
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return result;
	}

	public static long differentBetweenTwoDates(String date1, String date2) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			System.out.println(date1);
			System.out.println(date2);

			Date d1 = sdf.parse(date1);
			System.out.println(date1);
			Date d2 = sdf.parse(date2);
			System.out.println("ppppppppppppppp");

			long diff = d2.getTime() - d1.getTime();
			TimeUnit time = TimeUnit.DAYS;
			System.out.println("ppppppppppppppp");

			long difference = time.convert(diff, TimeUnit.MILLISECONDS);
			System.out.println("diffrence is" + difference);
			System.out.println("ppppppppppppppp");

			return difference;

		} catch (Exception e) {

		}
		return 0;
	}

	public static String getExpiryDateFomat(String date) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("%D %M %Y");
		Date d1 = sdf.parse(date);
		System.out.println("formated date is==" + d1);
		return sdf.format(d1);
	}

	public String addMonth(Date inputDate, int monthToAddNumber) {
		System.out.println("inputdate:" + inputDate + "month;" + monthToAddNumber);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(inputDate);
		// Add 'monthToAddNumber' months to inputDate
		calendar.add(Calendar.MONTH, monthToAddNumber);
		System.out.println("gettime" + calendar.getTime());
		Date d = calendar.getTime();
		SimpleDateFormat dformat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
		String nextdate = dformat.format(d);
		return nextdate;
	}

	private Date getCurrentDate() {
		java.util.Date date = null;
		try {
			long millis = System.currentTimeMillis();
			date = new java.util.Date(millis);
			System.out.println(date);
		} catch (Exception e) {
			System.out.println("Exception in current time:" + e.getMessage());
		}
		return date;
	}

	public static int datetomillisecond(String date) {
		int res = 0;
		try {

			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date d2 = df1.parse(date);
			res = (int) (d2.getTime() / 1000);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return res;
	}

	public static Date converttodateymdhms(String dates) {
		Date df = null;
		try {
			System.out.println("converttodateymdhms" + dates);
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			df = sd.parse(dates);

		} catch (ParseException e) {
			System.out.print(e.getMessage());
		}
		System.out.println("convertexpirydate:" + df);
		return df;
	}

	public static String tocalc_hour_add_date(int hh, int mm, int ss) {
		String end_time = "";
		try {
			Calendar calendar = Calendar.getInstance();
			System.out.println("Original = " + calendar.getTime());

			// Substract 2 hour from the current time
			calendar.add(Calendar.HOUR, hh);

			// Add 30 minutes to the calendar time
			calendar.add(Calendar.MINUTE, mm);

			// Add 300 seconds to the calendar time
			calendar.add(Calendar.SECOND, ss);
			System.out.println("Updated  = " + calendar.getTime());
			Date d = calendar.getTime();

			end_time = formatdatetoymdhms(d);
			System.out.println("Stirnf date:" + end_time);
		} catch (Exception e) {
		}
		return end_time;
	}

	public static String getcurrentdate_ymd() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
		return currentDate;
	}

	public static String converttodatetodate(String fdate) throws ParseException {
		String fdate1 = "";
		try {

			if (fdate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd");
				Date df = sd.parse(fdate);
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(df);
				calendar.add(Calendar.MONTH, 1);
				Date date = calendar.getTime();
				SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				fdate1 = sd1.format(date);
				System.out.println("Current Date: " + fdate1);

			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return fdate1;
	}

	public static String formatdatetoymdhms(Date date) {
		String result = "";
		try {
			DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy", Locale.US);
			Date res = (Date) formatter.parse(date.toString());
			SimpleDateFormat formats = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			result = formats.format(res);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return result;
	}

	public static String getcurrentdates() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
		return currentDate;
	}

	public static String curdate() {
		Date date = new Date();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
		return currentDate;
	}

	public static String getcurrentdatetime() {
		String currentdatetime = "";
		try {
			Date d = new Date();
			SimpleDateFormat formats = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			currentdatetime = formats.format(d);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return currentdatetime;
	}

	public static int secondsToTimeInInteger(int seconds) {
		int time = 0;
		try {
			Calendar calendar = Calendar.getInstance();
			calendar.add(Calendar.SECOND, seconds);
			Date date = calendar.getTime();
			System.out.println("Updated  = " + date);
			time = (int) (date.getTime() / 1000);
			System.out.println("End time:" + time);

		} catch (Exception e) {
			System.out.println("Exception at secondsToTime: " + e.getMessage());
		}
		return time;
	}

	public static String get_slab_date() {
		String slab_date = "";
		try {
			int[] d = { 7, 14, 21, 28, 7 };
			int[] m = { 0, 1 };
			int day_cal = getcurrentday();

			int day = d[((day_cal - 1) / 7)];

			int month = m[((day_cal - 1) / 28)];

			int year = getcurrentyear();

			int cur_mon = get_cur_month();

			Calendar gc = new GregorianCalendar();
			gc.set(Calendar.YEAR, year);

			gc.set(Calendar.MONTH, cur_mon);
			gc.set(Calendar.DAY_OF_MONTH, day);
			gc.add(Calendar.MONTH, month);

			slab_date = formatdatetoymdhms(gc.getTime());

		} catch (Exception e) {
			System.out.println("Exception in get slap date:" + e.getMessage());
		}
		return slab_date;
	}

	public static boolean isValidDate(String dateString) {
		if (dateString == null)
			return false;

		// Define exact format without milliseconds
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		format.setLenient(false);

		try {
			System.out.println("datestring:" + dateString);
			// Parse the date
			format.parse(dateString);

			// Extra check: after parsing, format back and compare with original
			// This ensures no extra ".0" or other characters are present
			String reformatted = format.format(format.parse(dateString));
			return reformatted.equals(dateString);
		} catch (ParseException e) {
			return false;
		}
	}

	public static String ymdhmss(String dates) {
		String res = null;
		try {
			System.out.println("date***:" + dates);
			if (dates != null) {

				if (isValidDate(dates)) {
					res = dates;
				} else {
					DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
					Date date = inputFormat.parse(dates);

					DateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					res = outputFormat.format(date);
				}

			}

		} catch (Exception e) {
			System.out.print("Exception in dateform ymdhmss:" + e.getMessage());
		}

		return res;
	}

	public static int getcurrentday() {
		int day = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			day = cal.get(Calendar.DATE);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return day;
	}

	public static int getcurrentyear() {
		int year = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			year = cal.get(Calendar.YEAR);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return year;
	}

	public static int get_cur_month() {
		int month = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			month = cal.get(Calendar.MONTH);
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return month;
	}

	public static int getCurrentMonth() {
		int month = 0;
		try {
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			month = cal.get(Calendar.MONTH) + 1;
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return month;
	}

	public static Date get_current_ymdhms() {
		Date df = null;
		try {
			Date d = new Date();
			String a = formatdatetoymdhms(d);
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			df = sd.parse(a);
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return df;
	}

	public static String formatdatetoymd(Date date) {
		String result = "";
		try {
			DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy", Locale.US);
			Date res = (Date) formatter.parse(date.toString());
			SimpleDateFormat formats = new SimpleDateFormat("yyyy-MM-dd");
			result = formats.format(res);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return result;
	}

	public static int betweenDates_String(String firstDate, String secondDate) {
		Date Firstdate = converttodateymd(firstDate);
		Date Todate = converttodateymd(secondDate);
		long days = ChronoUnit.DAYS.between(Firstdate.toInstant(), Todate.toInstant());

		return (int) days;
	}

	public static Date converttodateymd(String dates) {
		Date df = null;
		try {
//	            System.out.println("converttodateymdhms");
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd");
			df = sd.parse(dates);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		// System.out.println("converttodateymdhms date:"+df);
		return df;
	}

	public static String oldexpirydate_getExpiryDateUsingViewableDays(String expiry_date, int days) {
		String expiryDate = "";
		try {
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date d = sd.parse(expiry_date);
			Calendar calendar = new GregorianCalendar(/* remember about timezone! */);
			calendar.setTime(d);
			calendar.add(Calendar.DATE, days);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			expiryDate = sdf.format(calendar.getTime()) + " 23:59:59";
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return expiryDate;
	}

	public static String convertdate(String fdate) throws ParseException {
		String fdate1 = "";
		try {
			if (fdate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date df = sd.parse(fdate);
				SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd");
				fdate1 = sd1.format(df);
			}
		} catch (Exception e) {
			System.out.print("Exception in convertdate:" + e.getMessage());
		}
		System.out.println("fdate1:" + fdate1);
		return fdate1;
	}

	public static String convertdateymdhms(String fdate) throws ParseException {
		String fdate1 = "";
		try {

			if (fdate != null) {
				SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd");
				Date df = sd.parse(fdate);
				SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				fdate1 = sd1.format(df);

			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
		return fdate1;
	}

	public static String getyesterdaydate() {
		Calendar calender = Calendar.getInstance();
		calender.add(Calendar.DATE, -1);
		Date date = calender.getTime();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
		return currentDate;
	}

	public static String adddaysbyexpdate(String date, int days) {
		String dat1 = null;
		try {
			Date d = converttodateymd(date);
			Calendar calendar = new GregorianCalendar(/* remember about timezone! */);
			calendar.setTime(d);
			calendar.add(Calendar.DATE, days);
			Date dat = null;
			dat = calendar.getTime();
			dat1 = formatdatetoymd(dat);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return dat1;
	}

	public static String GetDateUsingMonthNumberByStartingDate1(int year, int month) {
		String date = "";
		try {
			Calendar gc = new GregorianCalendar();
			gc.set(Calendar.YEAR, year);
//	            year = year;

			gc.set(Calendar.MONTH, month - 1);
			gc.set(Calendar.DAY_OF_MONTH, 1);

			Date monthStart = gc.getTime();
			SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
			date = format1.format(monthStart);
//	            System.out.println("start date : " + date + "-01");
		} catch (Exception e) {
			System.out.println("Exception In Dateformat class GetDateUsingMonthNumber Method : " + e.getMessage());
		}
		return date;
	}

	public static String GetDateUsingMonthNumberByEndDate(int year, int month) {
		String date = "";
		try {
			Calendar gc = new GregorianCalendar();
			gc.set(Calendar.YEAR, year);
//	            year = year;

			gc.set(Calendar.MONTH, month);
			gc.set(Calendar.DAY_OF_MONTH, 1);
			gc.add(Calendar.DATE, -1);

			Date monthStart = gc.getTime();
			gc.add(Calendar.MONTH, -1);
			gc.set(Calendar.DAY_OF_MONTH, gc.getActualMaximum(Calendar.DAY_OF_MONTH));
			Date monthEnd = gc.getTime();
			SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
			date = format1.format(monthStart);
			System.out.println("End Date :" + date);
		} catch (Exception e) {
			System.out.println("Exception In Dateformat class GetDateUsingMonthNumber Method : " + e.getMessage());
		}
		return date;
	}

	public static String dmy(String dates) {
		String res = null;
		try {
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd");
			Date df = sd.parse(dates);
			SimpleDateFormat sd1 = new SimpleDateFormat("dd-MM-yyyy");
			res = sd1.format(df);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return res;
	}

	public static String Formatdateymdhms(String dates) {
		String res = null;
		try {
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
			Date df = sd.parse(dates);
			SimpleDateFormat sd1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			res = sd1.format(df);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return res;
	}

	public static String dmy1(String dates) {
		String res = null;
		try {
			SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date df = sd.parse(dates);
			SimpleDateFormat sd1 = new SimpleDateFormat("dd-MM-yyyy");
			res = sd1.format(df);

		} catch (Exception e) {
			System.out.print(e.getMessage());
		}

		return res;
	}

	public static String getyesterdayYmd() {
		Calendar calender = Calendar.getInstance();
		calender.add(Calendar.DATE, -1);
		Date date = calender.getTime();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(date);
		return currentDate;
	}

	public static String get40Daysbeforedaydate() {
		Calendar calender = Calendar.getInstance();
		calender.add(Calendar.DATE, -40);
		Date date = calender.getTime();
		String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
		return currentDate;
	}
}

//Problem 6:
//Meeting Duration Calculator
//You are working on a system that calculates the duration of a meeting. The system needs to 
//calculate how long a meeting lasted based on its start time and end time. The meeting times are 
//given in 24-hour format (HH:MM). You need to calculate how much time the meeting lasted in 
//minutes.
//Input:
//Start time: 08:30
//End Time: 09:15
//Output: 45 minutes
//Input: 
//Start time: 00:00
//End Time: 01:00
//Output: 60 minutes
//Input:
//Start time: 09:00
//End time: 08:00
//Output: Invalid Input

package Level1;

public class Problem6 {
public static void main(String[] args) {
	String stTime="08:30";
	String endTime="09:15";
	System.out.println(check(stTime,endTime));
//	check(stTime,endTime);
}
static String check(String stTime,String endTime) {
	
	String[] st=stTime.split(":");
	String[] end=endTime.split(":");
	
	int stHr=Integer.parseInt(st[0]);
	int endHr=Integer.parseInt(end[0]);
	
	int stMin=Integer.parseInt(st[1]);
	int endMin=Integer.parseInt(end[1]);
	
	  int startTotal = stHr * 60 + stMin;
      int endTotal = endHr * 60 + endMin;
	
      if (endTotal < startTotal) {
          return "Invalid Input";
      }

      int duration = endTotal - startTotal;
      return duration + " minutes";
  }
}

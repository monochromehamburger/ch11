
public class Duration{
	
	private int hours;
	private int minutes;
	private int seconds;
	public Duration(int h, int m, int s){
		hours=h;
		minutes=m;
		seconds=s;
		if(this.seconds>=60){
			this.minutes+=this.seconds/60;
			this.seconds%=60;
		}
		if(this.minutes>=60){
			this.hours+=this.minutes/60;
			this.minutes%=60;
		}
	}
	public Duration(int totalSeconds){
		seconds=totalSeconds%60;
		totalSeconds/=60;
		minutes=totalSeconds%60;
		hours=totalSeconds/60;
	}
	
	public int getHours(){
		return hours;
	}
	public int getMinutes(){
		return minutes;
	}
	public int getSeconds(){
		return seconds;
	}
	public int getTotalSeconds(){
		return hours*3600+minutes*60+seconds;
	}
	
	public Duration	add(Duration d){
		Duration output=new Duration(getTotalSeconds()+d.getTotalSeconds());
		return output;
	}
	public void increment(int secs){
		this.seconds+=secs;
		if(this.seconds>=60){
			this.minutes+=this.seconds/60;
			this.seconds%=60;
		}
		if(this.minutes>=60){
			this.hours+=this.minutes/60;
			this.minutes%=60;
		}
	}
	
	public boolean equals(Duration other){
		if(hours==other.hours && minutes==other.minutes && seconds==other.seconds){
			return true;
		}
		return false;
	}
	public String toString(){
		return hours+":"+Duration.twoDigits(minutes)+":"+Duration.twoDigits(seconds);
	}
	public static String twoDigits(int number){
		if(number>=10){
			return ""+number;
		}
		return "0"+number;
	}
}

public class Temperature {
    private double temperature;
    private boolean isCelsius;
    public Temperature(double t) {
		temperature=t;
		isCelsius=true;
    }
    public Temperature(double t, boolean i){
		temperature=t;
		isCelsius=i;
	}
    public static Temperature fromFahrenheit(double amount){
		Temperature output=new Temperature(amount, false);
		return output;
	}
	public String toString(){
		return temperature+" C";
	}
	public boolean equals(Temperature other){
		return (getCelsius()==other.getCelsius());
	}
	public double getFahrenheit(){
		return 9.0/5*temperature+32;
	}
	public double getCelsius(){
		if(isCelsius)return temperature;
		return (temperature-32)*5.0/9;
	}
	public boolean warmerThan(Temperature other){
		return other.getCelsius()<getCelsius();
	}
	public void warm(double amount){
		temperature+=amount;
	}
	
	public boolean isFreezing(){
		return temperature<=0;
	}
}






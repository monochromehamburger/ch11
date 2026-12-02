
public class ClickCounter {
    private int maxClicks;
    private int currentClicks;

    public ClickCounter(int m) {
		maxClicks=m;
		currentClicks=0;
    }
    public int getCount(){
		return currentClicks;
	}
	public void reset(){
		currentClicks=0;
	}
    public void click(){
		if(maxClicks!=currentClicks)currentClicks++;
		
	}
	public String toString(){
		return "Count: "+currentClicks+"/"+maxClicks;
	}
	public boolean isFull(){
		return maxClicks==currentClicks;
	}
}






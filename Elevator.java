
public class Elevator{
	
	private int topFloor;
	private int currentFloor;
	private int floorsTravelled;
	public Elevator(int t){
		topFloor=t;
		currentFloor=1;
		floorsTravelled=0;
	}
	
	public int getCurrentFloor(){
		return currentFloor;
	}
	
	public int getFloorsTravelled(){
		return floorsTravelled;
	}
	public boolean goTo(int floor){
		if(1<=floor && floor<topFloor && floor!=currentFloor){
			floorsTravelled+=Math.abs(currentFloor-floor);
			currentFloor=floor;
			return true;
		}
		return false;
	}
	
	public String toString(){
		return "Floor "+currentFloor+" of "+topFloor;
	}
}

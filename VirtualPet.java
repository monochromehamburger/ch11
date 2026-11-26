
public class VirtualPet{
	
	private String name;
	private int hunger;
	private int happiness;
	public VirtualPet(String n){
		name=n;
	}
	
	public VirtualPet(String n, int hu, int ha){
		name=n;
		hunger=hu;
		happiness=ha;
		
	}
	public String getName(){
		return name;
	}
	
	public int getHunger(){
		return hunger;
	}
	public int getHappiness(){
		return happiness;
	}
	
	public void feed(){
		hunger=Math.max(0,hunger-3);
	}
	
	public void play(){
		happiness=Math.min(happiness+2, 10);
		hunger=Math.min(hunger+1, 10);
	}
	public boolean isHappy(){
		return happiness>=7 && hunger<=4;
	}
	public String toString(){
		return name+" (hunger "+hunger+" happiness "+happiness+")";
	}
	
}

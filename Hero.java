
public class Hero{
	
	private String name;
	private int health;
	private int maxHealth;
	private int power;
	private static int heroCount=0;
	public Hero(String n, int h, int p){
		name=n;
		health=h;
		maxHealth=h;
		power=p;
		heroCount++;
	}
	
	public String getName(){
		return name;
	}
	public int getHP(){
		return health;
	}
	public int getPower(){
		return power;
	}
	public boolean isDefeated(){
		return health==0;
	}
	public void takeDamage(int amount){
		health=Math.max(0, health-amount);
	}
	public void heal(int amount){
		if(health==0)return;
		health=Math.min(maxHealth, health+amount);
	}
	public boolean attack(Hero target){
		if(target.toString().equals(toString()))return false;
		if(target.getHP()==0 || health==0)return false;
		target.takeDamage(power);
		return true;
		
	}
	public String toString(){
		if(health==0)return name+" [DEFEATED]";
		return name+" [HP "+health+"/"+maxHealth+"]";
	}
	public static int getHeroCount(){
		return heroCount;
	}
}


public class Hero{
	
	private String name;
	private double health;
	private double maxHealth;
	private double power;
	private static int heroCount=0;
	private String type;
	private String counterType;
	private String[] moves;
	public Hero(String n, double h, int p, String t){
		name=n;
		health=h;
		maxHealth=h;
		power=p;
		heroCount++;
		type=t;
		moves=new String[4];
		moves[0]="Punch";
		moves[3]="Sleep";
		if(t.equals("Fire")){
			moves[1]="Fireball";
			moves[2]="Mega Fireball";
			counterType="Grass";
		}
		else if(t.equals("Water")){
			moves[1]="Hydro Pump";
			moves[2]="Rain";
			counterType="Fire";
		}
		else if(t.equals("Grass")){
			moves[1]="Vines";
			moves[2]="Tangle";
			counterType="Water";
		}
	}
	
	public String getName(){
		return name;
	}
	public double getHP(){
		return health;
	}
	public double getPower(){
		return power;
	}
	public boolean isDefeated(){
		return health==0;
	}
	public String getType(){
		return type;
	}
	public void takeDamage(double amount){
		health=Math.max(0, health-amount);
		System.out.println("Took "+amount+" Damage. "+this);
	}
	public void heal(int amount){
		if(health==0)return;
		health=Math.min(maxHealth, health+amount);
	}
	public boolean attack(Hero target, int index){
		if(target.toString().equals(toString()))return false;
		if(target.getHP()==0 || health==0)return false;
		if(target.type.equals(counterType)){
			if(index==1){
				target.takeDamage(power*1.5);
			}
			else if(index==2){
				if(Math.random()<0.5){
					target.takeDamage(power*3);
				}
				else{
					return false;
				}
			}
		}
		else if(target.counterType.equals(type)){
			if(index==1){
				target.takeDamage(power*0.5);
			}
			else if(index==2){
				if(Math.random()<0.5){
					target.takeDamage(power);
				}
				else{
					return false;
				}
			}
		}
		else{
			if(index==1){
				target.takeDamage(power);
			}
			else if(index==2){
				if(Math.random()<0.5){
					target.takeDamage(power*2);
				}
				else{
					return false;
				}
			}
		}
		if(index==0)target.takeDamage(power);
		if(index==3)takeDamage(-power);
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

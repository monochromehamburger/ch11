public class DiceLab {
    public static void main(String[] args) {
		int sevenCount=0;
		Die d1=new Die();
		Die d2=new Die();
		for(int i=0;i<1000;i++){
			d1.roll();
			d2.roll();
			int sum=d1.getValue()+d2.getValue();
			if(sum==7)sevenCount++;
		}
		double probability=(double)sevenCount/1000;
		System.out.println(probability);
		
		int count=0;
		boolean found=false;
		Die d3=new Die();
		Die d4=new Die();
		Die d5=new Die();
		while(!found){
			count++;
			d1.roll();
			d2.roll();
			d3.roll();
			d4.roll();
			d5.roll();
			if(d1.matches(d2) && d2.matches(d3) && d3.matches(d4) && d4.matches(d5)){
				found=true;
			}
		}
		System.out.println(count);
		
		int atLeast15=0;
		int atLeast9=0;
		Die first1=new Die(20);
		Die	second1=new Die();
		Die second2=new Die();
		for(int i=0;i<10000;i++){
			first1.roll();
			if(first1.getValue()>=15)atLeast15++;
			second1.roll();
			second2.roll();
			if(second1.getValue()+second2.getValue()>=9)atLeast9++;
		}
		System.out.println("D20 is at least 15 count: "+atLeast15);
		System.out.println("2 D6 is at least 9 count: "+atLeast9);
		if(atLeast15>atLeast9){
			System.out.println("One D20 dice rolling at least 15 is more common than 2 D6 dice summing at least 9");
		}
		else if(atLeast15<atLeast9){
			System.out.println("One D20 dice rolling at least 15 is less common than 2 D6 dice summing at least 9");
		}
		else{
			System.out.println("One D20 dice rolling at least 15 has the same frequency as 2 D6 dice summing at least 9");
		}
		
    }
}

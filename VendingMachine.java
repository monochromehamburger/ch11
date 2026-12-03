public class VendingMachine {
    private String name;
    private int amountLeft;
    private int cost;
    private int creditsLeft;
    private static int totalSold;
    public VendingMachine(String n, int a, int c) {
		name=n;
		amountLeft=a;
		creditsLeft=0;
		cost=c;
    }
    public static int getTotalSold(){
		return totalSold;
	}
	public boolean insert(int amount){
		if(amountLeft==0)return false;
		creditsLeft+=amount;
		return true;
	}
	
	public int purchase(){
		if(cost>creditsLeft)return -1;
		if(amountLeft<=0)return -1;
		amountLeft--;
		creditsLeft-=cost;
		totalSold++;
		return creditsLeft;
	}
	public int getCredit(){
		return creditsLeft;
	}
	public boolean isSoldOut(){
		return amountLeft<=0;
	}
	public int cancel(){
		int output=creditsLeft;
		creditsLeft=0;
		return output;
	}
	public String toString(){
		return name+": "+amountLeft+" left @ "+cost+"c, credit "+"0c";
	}
	
	
}






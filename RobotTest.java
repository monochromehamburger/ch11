public class RobotTest {
    public static void main(String[] args) {
        Robot r = new Robot("asdf", 0, 0);
        for(int i=0;i<4;i++){
			r.turnRight();
			r.forward(5);
		}
		System.out.println(r);
		System.out.println(r.getDistanceTravelled()); 
		System.out.println();
		Robot center=new Robot("james", 0, 0);
		
        Robot r3 = new Robot("move", 1, 1);
        Robot.moveTo(r3, -4,7);
        Robot.moveTo(r3, 0,0);
        System.out.println(r3.sameSpot(center));
        System.out.println();
		
		
        Robot r2 = new Robot("asdfg", 0, 0);
		int dist=1;
		while(r2.distanceTo(center)<=20){
			r2.turnRight();
			r2.forward(dist);
			dist++;
		}
		System.out.println(r2);
		System.out.println("Moves Made: "+(dist-1));
		System.out.println("Distance Travelled: "+r2.getDistanceTravelled());
    }
}

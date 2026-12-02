public class RGBColorTest {
    public static void main(String[] args) {
		RGBColor red=new RGBColor(255,0,0);
		RGBColor blue=new RGBColor(0,0,255);
		RGBColor[] colors=new RGBColor[6];
		colors[0]=red;
		for(int i=0;i<6;i++){
			colors[i]=new RGBColor((red.getRed()*(5-i)+blue.getRed()*i)/5, (red.getBlue()*(5-i)+blue.getBlue()*i)/5, (red.getGreen()*(5-i)+blue.getGreen()*i)/5);
		}
		for(int i=0;i<6;i++){
			System.out.println(colors[i]);
		}
		
		/*
RGBColor c1 = new RGBColor(200, 100, 300);
RGBColor c2 = c1;
RGBColor c3 = new RGBColor(200, 100, 255);
System.out.println(c1);
System.out.println(c1 == c3);
System.out.println(c1.equals(c3));
c2.brighten(50);
System.out.println(c1);
RGBColor c4 = c1.mix(c3);
System.out.println(c4);
c4.inverse();
System.out.println(c4.toHex());
System.out.println(c1 == c2);

Predicted output:
rgb(200, 100, 255)
false
true
rgb(250, 150, 255)
rgb(225, 125, 255)
rgb(225, 125, 255)
true
1) changing c2 changes c1 because they both have the same reference.
2) .equals() uses .toString() which converts the objects to strings. This fixes the comparing by reference problem.
3) c4.inverse() does not set the value of c4. The correct form is c4=c4.inverse();

		 **/
    }
}

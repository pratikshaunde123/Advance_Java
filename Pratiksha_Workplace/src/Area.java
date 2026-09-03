import java.util.*;
public class Area {

	public static void main(String[] args) {
		//Write A program to calculate area of triangle,rectangle
		float Base,height,length,width;
		float triangle,rectangle;
		System.out.println("Enter the calculate of the area of triangle and rectangle");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("\nEnter the base value:");
		Base=sc.nextInt();
		
		System.out.println("\nEnter the height value:");
		height=sc.nextInt();
		
		System.out.println("\nEnter the length of the value:");
		length=sc.nextInt();
		
		System.out.println("\nEnter the width of the value:");
		width=sc.nextInt();
		
		triangle= 0.5f*Base*height;
		rectangle= length*width;
		
System.out.println("\n triangle value:"+triangle);
System.out.println("\n reactangle value: "+ rectangle);
	}

}

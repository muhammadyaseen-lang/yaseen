package lab1;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x=10;
		int y=20;
		
		for(int i = 1;i<=10 ;i++)
	    {
		    for(int j = 1;j<=x ;j++)
		    {
			    System.out.print("*");
		    }
		    
		    x--;
		 System.out.print(System.lineSeparator());   
	    }
	}
}

package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x = false;
		boolean y =false;
		boolean a =false;
		boolean b =false;
		boolean c =false;
		int input = 1;
		switch(input)
		{
		case 10:
		case 11:
			x=true;
			break;
		default:
			x=false;
		}
		switch(input)
		{
		case 1:
		case 11:
			y=true;
			break;
		default:
			y=false;
		}
		
	
		boolean e1= x==true;
		boolean e2=y==true;
		boolean e3 = (x!=y);
		 a =(e1&&e2);
		 b=(e1||e3);
		 if(x&&y)
		 {c=false;}
		 else if (x&&!y)
		 {c=true;}
		 else if (!x&&y)
		 {c=false;}
		 else if (!x&&!y)
		 {c=true;}
		 else
		 {c=false;}
		 System.out.println("x = " + x);
	        System.out.println("y = " + y);
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);
	        System.out.println("c = " + c);




		

	}

}

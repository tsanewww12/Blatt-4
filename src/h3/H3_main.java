package h3;

public class H3_main {

	public static void main(String[] args) {
		float celsiusFloat=14;
		float fahrenheitFloat=21;
		double celsiusDouble=14.2;
		double fahrenheitDouble=21;
	    fahrenheitFloat =(float)(celsiusFloat)*(9f/5f) +32;
	    fahrenheitDouble =(double)(celsiusDouble)*(9.0/5.0) +32;
	    System.out.println("Grad Fahrenheit mit float-Werten :" + fahrenheitFloat);
	    System.out.println("Grad Fahrenheit mit double-Werten :" + fahrenheitDouble);
	    

	}

}

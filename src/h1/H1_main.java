package h1;

public class H1_main {

	public static void main(String[] args) {
		int zone = 1;
		double price = 2;
		switch (zone)
		{
		
		case 1:
			price=price;
			System.out.println("Gesamter Preis : " + price + "€");
			break;
		case 2:
			price=2.35;
			System.out.println("Gesamter Preis : " + price + "€");
			break;
		case 3:
		case 4:
			price=2.85;
			System.out.println("Gesamter Preis : " + price + "€");
			break;
		case 5:
			price=3.55;
			System.out.println("Gesamter Preis : " + price + "€");
			break;
		case 6:
			price=4;
			System.out.println("Gesamter Preis : " + price + "€");
			break;
		default:
			System.out.println("Es gibt nicht so viele Zonen.");
			
		
		
		
		}

	}

}

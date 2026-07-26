import java.util.Scanner;

public class Electri {
public void calculateElectricityBill() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter Your Units");
	int units=sc.nextInt();
	
	if(units<=100) {
		System.out.println("Your Total Bill is"+units*5);
	}else if(units<=200) {
		System.out.println("YOur Total Bill is"+units*7);
	}else {
		System.out.println("Your Total Bill is"+units*10);
	}
	sc.close();
}
public static void main(String[] args) {
	Electri el = new Electri();
	el.calculateElectricityBill();
}
}

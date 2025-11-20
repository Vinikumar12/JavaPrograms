package introjava;
import java.util.Scanner;
public class Resaturant {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		Resaturant r=new Resaturant();
		System.out.println("Select the Food category");
		System.out.println("1.South Indian \n2.North Indian \n3.Chinese");
		String o=sc.next();
		if(o.equals("1")) {
			r.SouthIndian();
		}
		else if(o.equals("2")) {
			r.NorthIndian();
		}
		else if(o.equals("3")) {
			r.Chinese();
		}
		else {
			System.out.println("Invalid option");
		}
		
	}
	void SouthIndian() {
		System.out.println("Select the one food items");
		double idlyprice=20.0;
		double biryaniprice=150.0;
		double meals=80.0;
		System.out.println("a.Idly Sambar="+idlyprice+"\nb.Biryani="+biryaniprice+"\nc.Andhra meals="+meals);
		System.out.println("enter your option:");
		String opt=sc.next();
		if(opt.equals("a")) {
			System.out.println("Enter quantity:");
			int quantity1=sc.nextInt();
			if(quantity1>=3) {
				double total1=(quantity1*idlyprice)-20;
				System.out.println("Total bill:"+total1);
			}
			else if(quantity1==2) {
				double total2=(quantity1*idlyprice)-10;
				System.out.println("Total bill:"+total2);

			}
			else if(quantity1==1) {
				double total7=(quantity1*idlyprice);
				System.out.println("total bill:"+total7);
				System.out.println("No discount");
			}
			
		}
		else if(opt.equals("b")) {
			System.out.println("Enter quantity:");
			int quantity2=sc.nextInt();
			if(quantity2>=3) {
				double total3=(quantity2*biryaniprice)-20;
				System.out.println("Total bill:"+total3);
			}
			else if(quantity2==2) {
				double total4=(quantity2*biryaniprice)-10;
				System.out.println("total bill:"+total4);
				

			}
			else if(quantity2==1) {
				double total7=(quantity2*biryaniprice);
				System.out.println("total bill:"+total7);
				System.out.println("No discount");
			}
			

		}
		else if(opt.equals("c")) {
			System.out.println("Enter quantity:");
			int quantity3=sc.nextInt();
			if(quantity3>=3) {
				double total5=(quantity3*meals)-20;
				System.out.println("Total bill:"+total5);
			}
			else if(quantity3==2) {
				double total6=(quantity3*meals)-10;
				System.out.println("total bill:"+total6);
				

			}
			else if(quantity3==1) {
				double total=(quantity3*meals);
				System.out.println("total bill:"+total);
				System.out.println("No discount");
			}

		}
		else {
			System.out.println("eneter correct option");
			SouthIndian();
		}
	}
		void NorthIndian() {
			System.out.println("Select the one food items");
			double chapathi=30.0;
			double parota=60.0;
			double pavbhaji=50.0;
			System.out.println("a.chapathi="+chapathi+"\nb.parota="+parota+"\nc.pavbhaji="+pavbhaji);
			
			System.out.println("enter your option:");
			String opt=sc.next();
			if(opt.equals("a")) {
				System.out.println("Enter quantity:");
				int quantity1=sc.nextInt();
				if(quantity1>=3) {
					double total1=(quantity1*chapathi)-20;
					System.out.println("Total bill:"+total1);
				}
				else if(quantity1==2) {
					double total2=(quantity1*chapathi)-10;
					System.out.println("Total bill:"+total2);

				}
				else if(quantity1==1) {
					double total=(quantity1*chapathi);
					System.out.println("total bill:"+total);
					System.out.println("No discount");
				}
				
			}
			else if(opt.equals("b")) {
				System.out.println("Enter quantity:");
				int quantity2=sc.nextInt();
				if(quantity2>=3) {
					double total3=(quantity2*parota)-20;
					System.out.println("Total bill:"+total3);
				}
				else if(quantity2==2) {
					double total4=(quantity2*parota)-10;
					System.out.println("total bill:"+total4);
					

				}
				else if(quantity2==1) {
					double total=(quantity2*parota);
					System.out.println("total bill:"+total);
					System.out.println("No discount");
				}
				

			}
			else if(opt.equals("c")) {
				System.out.println("Enter quantity:");
				int quantity3=sc.nextInt();
				if(quantity3>=3) {
					double total5=(quantity3*pavbhaji)-20;
					System.out.println("Total bill:"+total5);
				}
				else if(quantity3==2) {
					double total6=(quantity3*pavbhaji)-10;
					System.out.println("total bill:"+total6);
					

				}
				else if(quantity3==1) {
					double total7=(quantity3*pavbhaji);
					System.out.println("total bill:"+total7);
					System.out.println("No discount");
				}

			}
			else {
				System.out.println("enter correct option");
				NorthIndian();
			}
		
		
	}
		void Chinese() {
			System.out.println("Select the one food items");
			double noodles=40.0;
			double manchuriya=75.0;
			double friedrice=60.0;
			System.out.println("a.noodles="+noodles+"\nb.manchuriya="+manchuriya+" \nc.chicken fried rice="+friedrice);
			
			System.out.println("enter your option:");
			String opt=sc.next();
			if(opt.equals("a")) {
				System.out.println("Enter quantity:");
				int quantity1=sc.nextInt();
				if(quantity1>=3) {
					double total1=(quantity1*noodles)-20;
					System.out.println("Total bill:"+total1);
				}
				else if(quantity1==2) {
					double total2=(quantity1*noodles)-10;
					System.out.println("Total bill:"+total2);

				}
				else if(quantity1==1) {
					double total7=(quantity1*noodles);
					System.out.println("total bill:"+total7);
					System.out.println("No discount");
				}
				
			}
			else if(opt.equals("b")) {
				System.out.println("Enter quantity:");
				int quantity2=sc.nextInt();
				if(quantity2>=3) {
					double total3=(quantity2*manchuriya)-20;
					System.out.println("Total bill:"+total3);
				}
				else if(quantity2==2) {
					double total4=(quantity2*manchuriya)-10;
					System.out.println("total bill:"+total4);
					

				}
				else if(quantity2==1) {
					double total7=(quantity2*manchuriya);
					System.out.println("total bill:"+total7);
					System.out.println("No discount");
				}
				

			}
			else if(opt.equals("c")) {
				System.out.println("Enter quantity:");
				int quantity3=sc.nextInt();
				if(quantity3>=3) {
					double total5=(quantity3*friedrice)-20;
					System.out.println("Total bill:"+total5);
				}
				else if(quantity3==2) {
					double total6=(quantity3*friedrice)-10;
					System.out.println("total bill:"+total6);
					

				}
				else if(quantity3==1) {
					double total7=(quantity3*friedrice);
					System.out.println("total bill:"+total7);
					System.out.println("No discount");
				}
				

			}
			else {
				System.out.println("select correct option");
				Chinese();
			}
			
		}
}



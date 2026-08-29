import java.util.*;

class Amazon 
{
	static Scanner sc = new Scanner(System.in);
	static boolean user_exists;
	static int db_uid ;
	static long db_contact ;
	static int db_password ;
	
	static String overall_orders="";
	static double overall_price;
	static double temp_price;
	static String temp_orders="";
	
	public static void signUp(){
		if(!user_exists){
			System.out.println("\t\t\tWelcome to Sign Up");
			System.out.println("Create the user id");
			db_uid = sc.nextInt();
			
			long temp_contact =0;
			int contact_length = 0;
			do{
				contact_length = 0;
				System.out.println(" Enter your contact number Correctly");
				long contact = sc.nextLong();
				temp_contact = contact;
				
				while(contact!=0){
					contact_length++;
					contact/=10;
				}
			}while(contact_length != 10);
			
			db_contact = temp_contact;
			
			int temp_pass =0;
			int pass_length = 0;
			do{
				pass_length = 0;
			System.out.print("Create the password it must alteast 4 characters : ");
			int password = sc.nextInt();
			temp_pass = password;
			
				while(password!=0){
					pass_length++;
					password/=10;
				}
			}while(pass_length < 4);
			
			db_password = temp_pass;
			user_exists = true;
			System.out.println("----------------------------- Sign Up successfully -----------------------------");
		}
		else {
			System.out.println("User Already Exists Please... Login ");
			return;
		}
	}
	
	public static boolean login(){
		if(user_exists){
			System.out.println("\t\t\tWelcome to Login");
			
			int user_uid = 0;
			int user_password =0;
			
			boolean isUserNotValid = true;
			do{
				System.out.print("Enter the user id : ");
				user_uid= sc.nextInt();
			
				System.out.print("Enter the password : ");
				user_password= sc.nextInt();
				
				if(user_uid == db_uid && user_password == db_password){
					isUserNotValid = false;
				}
			}while(isUserNotValid);
			
			System.out.println("----------------------------- Login successfully -----------------------------");
			
			
			return true;
		}
		else {
			System.out.println("User Not Found Please... Sign Up ");
			return false;
		}
	}
	
	public static void forgetCredentials() throws Exception{
		if(user_exists){
			long temp_contact =0;
			int contact_length = 0;
			
			do{
				contact_length = 0;
				System.out.println(" Enter your contact number Correctly");
				long contact = sc.nextLong();
				temp_contact = contact;
			
				while(contact!=0){
					contact_length++;
					contact/=10;
				}
			}while(contact_length != 10 ||  temp_contact!=db_contact);
			
			boolean isVerficationFailed=true;
			
			do{
				System.out.println("OTP Sending ...");
				Thread.sleep(2000);
			
				int sys_otp = (int) (Math.random()*9999+9999);
				System.out.println("Amazon shopping OTP : "+sys_otp);
				System.out.print("Enter the OTP  : ");
				int user_otp = sc.nextInt();
				
				if(sys_otp == user_otp){
					isVerficationFailed =false;
					System.out.println("--------------------- OTP Verified ---------------------");
				}
			}while(isVerficationFailed);
			
			System.out.println("update the user id");
			db_uid = sc.nextInt();
			
			int temp_pass =0;
			int pass_length = 0;
			do{
				pass_length = 0;
			System.out.print("update the password it must alteast 4 characters : ");
			int password = sc.nextInt();
			temp_pass = password;
			
				while(password!=0){
					pass_length++;
					password/=10;
				}
			}while(pass_length < 4);
			
			db_password = temp_pass;
			
			System.out.println("-------------------- Credentials Updated --------------------");
		}
		
		else {
			System.out.println("User Not Found Please ... Sign Up ");
			return;
		}
	}
	
	public static double shirts_properties(double price,String shirt){
		
		String order = shirt+" - ";
		
		// half or full
		System.out.println("1. Full Hand\n2. Half Hand");
		System.out.print("Enter your choice  : ");
		int choice = sc.nextInt();
		 switch(choice){
			 case 1-> {
				order+=" Full Hand";
				price+= 100;
			}
			case 2-> 
			 {
				order+=" Half Hand";
				price+= 50;
			 }
			
			default ->{
				order+=" Half Hand";
				price+=100;
			}
		 }
		 
		// color
		System.out.println("1. White\n2. Blue\n3. Green");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" White";
				price+= 50;
			 }
			case 2-> {
				order+=" Blue";
				price+= 100;
			}
			case 3-> {
				order+=" Green";
				price+= 150; 
			}
			default ->{
				order+=" White";
				price+=50; 
			}
		 }
		 
		 // Material
		System.out.println("1. Cotton\n2. Polisher\n3. Ligrah");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" Cotton";
				price+= 200;
			 }
			case 2-> {
				order+=" Polisher";
				price+= 150;
			}
			case 3-> {
				order+=" Ligrah";
				price+= 250;
			}
			default ->{
				order+=" Cotton";
				price+=200;
			}
		 }
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Enter the quantity : ");
		 int quan = sc.nextInt();
		 if(quan < 1) quan =1;
		 price*=quan;
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Please ... Confirm the Order ");
		 System.out.println("1.Yes\n2. No");
		 choice = sc.nextInt();
		 
		 if(choice == 1){
			 temp_price+=price;
			 temp_orders+="\n"+order+" - "+quan+" - "+price;
			 System.out.println("Order Placed");
			 return price;
		 }
		 else{
			 System.out.println("Order Cancelled");
			 return 0;
		 }
	}
	
	public static void shirt(){
		System.out.println("---------------------- Explore the World of Shirts ---------------------- ");
		
		boolean user_shopping = true;
		do{
			System.out.println("1.Formal Shirts\n2. Casual Shirts\n3. T shirt\n4. Exit");
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			
			
			double price = 0;
			switch(choice){
				case 1-> price = shirts_properties(500,"Formal Shirts");	
				case 2-> price = shirts_properties(400,"Casual Shirts");	
				case 3-> price = shirts_properties(300,"T Shirts");	
				case 4-> user_shopping = false;
				
				default -> System.out.println("Please enter valid input");
			}
			
			
		}while(user_shopping);
		
		System.out.println(temp_orders+" "+temp_price);
		return;
	}
	
	public static double pant_properties(double price,String pant){
		
		String order = pant+" - ";
		
		// half or full
		boolean is_shopping = false;
		int choice = 0;
		do{
			System.out.println("1.Small \n2.Medium\n3. Large\n4. XL\n5. XXL");
			System.out.print("Enter your Size  : ");
			 choice = sc.nextInt();
			switch(choice){
				
				case 1-> {
					order+=" Small";
					price+= 100;
				}
				case 2-> 
				{
					order+=" Medium";
					price+= 150;
				}
				case 3-> 
				{
					order+=" Large";
					price+= 200;
				}
				case 4-> 
				{
					order+=" XL";
					price+= 250;
				}
				case 5-> 
				{
					order+=" XXL";
					price+= 300;
				}
			
				default ->{
					is_shopping =true;
					System.out.println("Please Enter the size ");
				}
			}
		 }while(is_shopping);
		
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Enter the quantity : ");
		 int quan = sc.nextInt();
		 if(quan < 1) quan =1;
		 price*=quan;
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Please ... Confirm the Order ");
		 System.out.println("1.Yes\n2. No");
		 choice = sc.nextInt();
		 
		 if(choice == 1){
			 temp_price+=price;
			 temp_orders+="\n"+order+" - "+quan+" - "+price;
			 System.out.println("Order Placed");
			 return price;
		 }
		 else{
			 System.out.println("Order Cancelled");
			 return 0;
		 }
	}
	
	public static void pant(){
		System.out.println("---------------------- Explore the World of Pants ---------------------- ");
		
		boolean user_shopping = true;
		do{
			System.out.println("1.Formal Pants \n2. Casual Pants\n3. Jeans\n4. Exit");
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			
			double price = 0;
			switch(choice){
				case 1-> price = pant_properties(600,"Formal Pants");	
				case 2-> price = pant_properties(400,"Casual Pants");	
				case 3-> price = pant_properties(500,"Jeans");	
				case 4-> user_shopping = false;
				
				default -> System.out.println("Please enter valid input");
			}
			
			
		}while(user_shopping);
		
		System.out.println(temp_orders+" "+temp_price);
		return;
	}
	
	public static double laptop_properties(double price,String laptop){
		
		String order = laptop+" - ";
		
		// RAM
		System.out.println("1. 4GB Ram\n2. 8GB Ram\n3. 12GB Ram");
		System.out.print("Enter your choice  : ");
		int choice = sc.nextInt();
		 switch(choice){
			 case 1-> {
				order+=" 4GB Ram";
				price+= 2000;
			}
			case 2-> 
			 {
				order+=" 8GB Ram";
				price+= 4000;
			 }case 3-> 
			 {
				order+=" 12GB Ram";
				price+= 6000;
			 }
			
			default ->{
				order+=" 8GB Ram";
				price+=4000;
			}
		 }
		 
		// ROM
		System.out.println("1. 128GB Storage \n2. 512GB Storage\n3. 1TB Storage");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" 128GB Storage";
				price+= 1500;
			 }
			case 2-> {
				order+=" 512GB Storage";
				price+= 3000;
			}
			case 3-> {
				order+=" 1TB Storage";
				price+= 5000; 
			}
			default ->{
				order+=" 128GB Storage";
				price+= 1500;
			}
		 }
		 
		 // GEN
		System.out.println("1. 10Th Gen\n2. 11Th Gen\n3. 12Th Gen");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" 10Th Gen";
				price+= 2000;
			 }
			case 2-> {
				order+=" 11Th Gen";
				price+= 4000;
			}
			case 3-> {
				order+=" 12Th Gen";
				price+= 6000;
			}
			default ->{
				order+=" 12Th Gen";
				price+=200;
			}
		 }
		 
		 // Processor
		System.out.println("1. i3 intel Core\n2. i5 intel Core\n3. i7 intel Core\n 4. i9 intel Core");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" i3 intel Core";
				price+= 5000;
			 }
			case 2-> {
				order+=" i5 intel Core";
				price+= 10000;
			}
			case 3-> {
				order+=" i7 intel Core";
				price+= 15000;
			}
			case 4-> {
				order+=" i9 intel Core";
				price+= 20000;
			}
			default ->{
				order+=" i5 intel Core";
				price+= 10000;
			}
		 }
		 
		 
		 System.out.println(order+" "+price);
		 
		 System.out.println("Enter the quantity : ");
		 int quan = sc.nextInt();
		 if(quan < 1) quan =1;
		 price*=quan;
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Please ... Confirm the Order ");
		 System.out.println("1.Yes\n2. No");
		 choice = sc.nextInt();
		 
		 if(choice == 1){
			 temp_price+=price;
			 temp_orders+="\n"+order+" - "+quan+" - "+price;
			 System.out.println("Order Placed");
			 return price;
		 }
		 else{
			 System.out.println("Order Cancelled");
			 return 0;
		 }
	}
	
	public static void laptop(){
		System.out.println("---------------------- Explore the Electronic World of Laptop ---------------------- ");
		
		boolean user_shopping = true;
		do{
			System.out.println("1.Dell \n2. HP\n3. Lenovo\n4. Mac\n5. Exit");
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1-> laptop_properties(50000,"Dell Laptop");	
				case 2-> laptop_properties(40000,"HP Laptop");	
				case 3-> laptop_properties(30000,"LENOVA Laptop");	
				case 4-> laptop_properties(100000,"MAC Laptop");
				case 5-> user_shopping = false;
				
				default -> System.out.println("Please enter valid input");
			}
			
			
		}while(user_shopping);
		
		System.out.println(temp_orders+" "+temp_price);
		return;
	}
	
	// SmartPhone
	public static double smartPhone_properties(double price,String phone){
		
		String order = phone+" - ";
		
		// RAM
		System.out.println("1. 4GB Ram\n2. 6GB Ram\n3. 8GB Ram");
		System.out.print("Enter your choice  : ");
		int choice = sc.nextInt();
		 switch(choice){
			 case 1-> {
				order+=" 4GB Ram";
				price+= 2000;
			}
			case 2-> 
			 {
				order+=" 6GB Ram";
				price+= 4000;
			 }case 3-> 
			 {
				order+=" 8GB Ram";
				price+= 6000;
			 }
			
			default ->{
				order+=" 6GB Ram";
				price+=4000;
			}
		 }
		 
		// ROM
		System.out.println("1. 64GB Storage \n2. 128GB Storage\n3. 256GB Storage");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" 64GB Storage";
				price+= 3000;
			 }
			case 2-> {
				order+=" 128GB Storage";
				price+= 4000;
			}
			default ->{
				order+=" 256 GB Storage";
				price+= 5000;
			}
		 }
		 
		
		 
		 // Processor
		System.out.println("1. MediaTeck\n2. Snap Dragon");
		System.out.print("Enter your choice  : ");
		choice = sc.nextInt();
		 switch(choice){
			case 1-> 
			 {
				order+=" MediaTeck Tech";
				price+= 3000;
			 }
			case 2-> {
				order+=" Snap Dragon";
				price+= 5000;
			}
			default ->{
				order+=" MediaTeck Tech";
				price+= 3000;
			 }
		 }
		 
		 
		 System.out.println(order+" "+price);
		 
		 System.out.println("Enter the quantity : ");
		 int quan = sc.nextInt();
		 if(quan < 1) quan =1;
		 price*=quan;
		 
		 System.out.println("The Total Price : "+price);
		 
		 System.out.println("Please ... Confirm the Order ");
		 System.out.println("1.Yes\n2. No");
		 choice = sc.nextInt();
		 
		 if(choice == 1){
			 temp_price+=price;
			 temp_orders+="\n"+order+" - "+quan+" - "+price;
			 System.out.println("Order Placed");
			 return price;
		 }
		 else{
			 System.out.println("Order Cancelled");
			 return 0;
		 }
	}
	

	
	
	
	
	public static void smartPhone(){
		System.out.println("---------------------- Explore the Electronic World of Smart Phone ---------------------- ");
		
		boolean user_shopping = true;
		do{
			System.out.println("1.Samsung \n2. Vivo\n3. Redmi\n4. Apple\n5. Exit");
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1-> smartPhone_properties(10000,"Samsung SmartPhone");	
				case 2-> smartPhone_properties(18000,"Vivo SmartPhone");	
				case 3-> smartPhone_properties(15000,"Redmi SmartPhone");	
				case 4-> smartPhone_properties(50000,"Apple SmartPhone");
				case 5-> user_shopping = false;
				
				default -> System.out.println("Please enter valid input");
			}
			
			
		}while(user_shopping);
		
		System.out.println(temp_orders+" "+temp_price);
		return;
	}
	
	
	public static void paymentGateway() throws Exception{
		System.out.println("------------------------------ Welcome to Amazon's Payments safe Environment ------------------------------");
		
		System.out.println("Payment Apps :\n\t1. Gpay\n\t2. Phonepay");
		
		System.out.println("Enter your choice : ");
		int choice = sc.nextInt();
		
		double gst_price = temp_price*5/100;
			System.out.println(" Products Price : "+temp_price);
			System.out.println("GST Price : "+gst_price);
			
			temp_price = temp_price+gst_price;
		
		double amount = 0;
		if(choice == 1){
			System.out.println("-------------------- Payments Through G-Pay --------------------");
			
			System.out.println(" Total Price : ------- "+temp_price);
			
			System.out.print("Enter the amount : ");
			amount=sc.nextDouble();
			
			if(temp_price == amount){
				// OTP Verification
				
				boolean isVerficationFailed=true;
			
				do{
					System.out.println("OTP Sending ...");
					Thread.sleep(2000);
			
					int sys_otp = (int) (Math.random()*9999+9999);
					System.out.println("Amazon shopping OTP : "+sys_otp);
					System.out.print("Enter the OTP  : ");
					int user_otp = sc.nextInt();
				
					if(sys_otp == user_otp){
						isVerficationFailed =false;
						System.out.println("--------------------- OTP Verified ---------------------");
					}
				}	while(isVerficationFailed);
				overall_price+=temp_price;
				overall_orders=overall_orders+"\n"+temp_orders;
				System.out.println("--------------------- Order Sucessfully Placed ---------------------");
				return;
			}
			
			while(temp_price != amount){
				System.out.println("Insufficient Amount ..... ");
				System.out.print("Enter the amount Correctly : ");
				amount=sc.nextDouble();
				
				if(temp_price == amount){
					// OTP Verification
					
					boolean isVerficationFailed=true;
			
				do{
					System.out.println("OTP Sending ...");
					Thread.sleep(2000);
			
					int sys_otp = (int) (Math.random()*9999+9999);
					System.out.println("Amazon shopping OTP : "+sys_otp);
					System.out.print("Enter the OTP  : ");
					int user_otp = sc.nextInt();
				
					if(sys_otp == user_otp){
						isVerficationFailed =false;
						System.out.println("--------------------- OTP Verified ---------------------");
					}
				}	while(isVerficationFailed);
				overall_price+=temp_price;
				overall_orders=overall_orders+"\n"+temp_orders;
				System.out.println("--------------------- Order Sucessfully Placed ---------------------");
					return;
				}
			}
		
		}
		else{
			System.out.println("-------------------- Payments Through Phone-Pay --------------------");
			
			System.out.println(" Total Price : ------- "+temp_price);
			
			System.out.print("Enter the amount : ");
			amount=sc.nextDouble();
			
			if(temp_price == amount){
				// OTP Verification
				
				boolean isVerficationFailed=true;
			
				do{
					System.out.println("OTP Sending ...");
					Thread.sleep(2000);
			
					int sys_otp = (int) (Math.random()*9999+9999);
					System.out.println("Amazon shopping OTP : "+sys_otp);
					System.out.print("Enter the OTP  : ");
					int user_otp = sc.nextInt();
				
					if(sys_otp == user_otp){
						isVerficationFailed =false;
						System.out.println("--------------------- OTP Verified ---------------------");
					}
				}	while(isVerficationFailed);
				overall_price+=temp_price;
				overall_orders=overall_orders+"\n"+temp_orders;
				System.out.println("--------------------- Order Sucessfully Placed ---------------------");
				
				return;
			}
			
			while(temp_price != amount){
				System.out.println("Insufficient Amount ..... ");
				System.out.print("Enter the amount Correctly : ");
				amount=sc.nextDouble();
				
				if(temp_price == amount){
					// OTP Verification
					
					boolean isVerficationFailed=true;
			
				do{
					System.out.println("OTP Sending ...");
					Thread.sleep(2000);
			
					int sys_otp = (int) (Math.random()*9999+9999);
					System.out.println("Amazon shopping OTP : "+sys_otp);
					System.out.print("Enter the OTP  : ");
					int user_otp = sc.nextInt();
				
					if(sys_otp == user_otp){
						isVerficationFailed =false;
						System.out.println("--------------------- OTP Verified ---------------------");
					}
				}	while(isVerficationFailed);
				overall_price+=temp_price;
				overall_orders=overall_orders+"\n"+temp_orders;
				System.out.println("--------------------- Order Sucessfully Placed ---------------------");
					return;
				}
			}
			
		}
		
		
		
	}
	
	// Home Page 
	public static void amazonHome() throws Exception{
		System.out.println("------------------------------ Welcome to Amazon Home ------------------------------");
		
		boolean user_shopping = true;
		do{
			
			System.out.println("1. Shirt\n2. Pant\n3. Laptop\n4. SmartPhone\n5. Exit");
			System.out.println("Enter your choice : ");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1-> shirt();
				case 2-> pant();
				case 3-> laptop();
				case 4-> smartPhone();
				case 5-> user_shopping=false;
			}
			
		}while(user_shopping);
		
		// User SHopping Complete
		
		//check price >0
		
		if(temp_price > 0){
				
				System.out.println(temp_price);
				
				System.out.println("Total Price is  : "+temp_price);
				
				System.out.println("Proceed for Payment Method : ");
				System.out.println("1. Yes Proceed for payment Method\n2. No cancel the order");
				System.out.print("Enter the choice : ");
				int choice=sc.nextInt();
				
				if(choice == 1){
					System.out.println("-------------- Redirecting To Payment Page .. --------------");
					
					Thread.sleep(2000);
					paymentGateway();
				}
				else{
					System.out.println("DO you want to exit from payment method\n Once your exit The orders will be cancelled");
					System.out.println("1. Yes -- Exit\n2. No --  Continue to Payment");
					System.out.print("Enter the choice : ");
					choice=sc.nextInt();
					
					if(choice == 1){
						System.out.println("--------------- Orders Cancelling ---------------");
						
						Thread.sleep(2000);
						
						temp_price = 0;
						temp_orders = "";
						return ;
						
					}
					else{
						System.out.println("-------------- Redirecting To Payment Page .. --------------");
					
						Thread.sleep(2000);
						paymentGateway();
						return;
					}
				}
		}
	}
	
	public static void orders(){
		System.out.println("--------------------- Your Orders ---------------------");
		
		System.out.println(overall_orders);
		System.out.println("The Total Price - "+overall_price);
		return;
	}
	
	public static void shoppingPage()throws Exception{
		System.out.println("------------------------------ Welcome to Amazon Shopping ------------------------------");
		
		boolean user_shopping = true;
		do{
			temp_orders="";
			temp_price=0;
			
			System.out.println("1. Shopping\n2. Orders\n3. Exit");
			System.out.println("Enter your choice : ");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1-> amazonHome();
				case 2-> orders();
				case 3-> user_shopping=false;
				default-> System.out.println("Enter the correct choice...... ");
			}
			
		}while(user_shopping);
	}
	
	
	public static void main(String[] args) throws Exception
	{
		System.out.println("------------------------------ Welcome to Amazon Shopping ------------------------------");
		
		boolean user_shopping = true;
		do{
			System.out.println("1. Sign Up\n2. Login\n3. Forget Credentials\n4. Exit");
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			
			switch(choice){
				case 1->{
					signUp();
				}
				
				case 2-> {
					boolean isLogin = login();
					if(isLogin)
						shoppingPage();
				}
				
				case 3-> forgetCredentials();
				case 4-> user_shopping = false;
				default-> System.out.println("-------------------- Please enter valid choices --------------------");
			}
			
		}while(user_shopping);
		
		System.out.println("---------------- Thanks for Visiting Our Shopping World ----------------");
	}
}


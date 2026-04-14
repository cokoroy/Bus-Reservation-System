package busreservationsystem;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class busv1 {
    
    
    public static void accessmethod(){
        
        Scanner input = new Scanner(System.in);
        
        
        int validation;
        String username , password;
        
        
        do{
            validation = 0;
            
            System.out.print("\nEnter username : ");
            username = input.nextLine();
            
            System.out.print("Enter password : ");
            password = input.nextLine();
            
            if(username.equals("matdan")){

            
            }else{
            
                System.out.print("\nWrong username");
                validation++;
            }
            
            if(password.equals("123")){

               
            }else{
            
                System.out.print("\nWrong password\n\n");
                validation++;
            }
            
        }while(validation > 0 );        

    }
    
    public static String datemethod() throws ParseException{
        
        String dateinput = "";
        int i = 0;
        Date date;
    
        Scanner input = new Scanner(System.in);
        
        do{
            i = 0;
            
            System.out.print("Enter departure date (dd/mm/yyyy) : ");
            dateinput = input.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");  
            date = sdf.parse(dateinput);  


             //Create 2 instances of Calendar
            Calendar cal1 = Calendar.getInstance();
            Calendar cal2 = Calendar.getInstance();

            //set the given date in one of the instance and current date in the other
            cal1.setTime(date);
            cal2.setTime(new Date());

            //now compare the dates using methods on Calendar
            if(cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)) {
                if(cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH)) {
                    // the date falls in current month
                }
            }else{
                System.out.print("You are only allowed to book ticket within current month\n");
                i++;
            }

        }while(i != 0);
        
        
        
        return dateinput;

    }
    
    public static String[] destinationmethod(){
        
        
        int loop;
        String destinationinput;
        String[] time = new String[1];
        
        Scanner input = new Scanner(System.in);
    
        String[] destinationtable = {"|  Kuantan       |   ",  "|  Kuala Lumpur  |   ", "|  Seremban      |   ", "|  Ipoh          |   ", "|  Alor Setar    |   "};
        Double[] pricearray = {19.60, 43.50, 49.00, 63.70, 60.50};
        String[] deptimearray = {"08:30AM", "12:00PM", "03:00PM","07:00PM", "11:00PM"};
        
        String[] destinationarray = {"kuantan", "kuala lumpur", "seremban", "ipoh", "alor setar"};
        
        System.out.println("--------------------------------------------------");
        System.out.println("|  Destination   |   Price  |   Departure Time   |");
        System.out.println("--------------------------------------------------");
        for(int i = 0; i<destinationtable.length; i++){
        
            System.out.print(destinationtable[i] + pricearray[i] + "   |       " + deptimearray[i] + "      |");
            System.out.println();
        }
        System.out.println("--------------------------------------------------\n");
        
        do{ //  do-while loop to check 
            loop = 0;
            System.out.print("Enter destination : ");
            destinationinput = input.nextLine();

            for(int i = 0; i<destinationarray.length; i++){
                

                if(destinationinput.equalsIgnoreCase(destinationarray[i])){
                        time[0] = deptimearray[i];
                         loop = 0;
                         break;
                }else{
                    
                    loop++;
                }

            }
            
            if(loop != 0){
            
                System.out.print("\nUnavailable destination, please try again\n\n");
            }
        }while(loop != 0);
        
        String returnvalue[] = new String[2];
        
         returnvalue[0] = destinationinput;
         returnvalue[1] = time[0];
        
         return returnvalue;
        
    }
    
    public static String seatnumbermethod(){
        
        Scanner input = new Scanner(System.in);
    
        String[][] seatnumberarray ={{"1A", "1B", "1C"},
                                     {"2A", "2B", "2C"},
                                     {"3A", "3B", "3C"},
                                     {"4A", "4B", "4C"},
                                     {"5A", "5B", "5C"},
                                     {"6A", "6B", "6C"},
                                     {"7A", "7B", "7C"},
                                     {"8A", "8B", "8C"},
                                     {"9A", "9B", "9C"},
                                     {"10A", "10B", "10C"}};
        
        
        Boolean[][] seatnumberbool ={{false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false},
                                     {false, false, false}};       
        
        for(int i = 0; i<seatnumberarray.length;i++){
        
            for(int k = 0; k<3;k++){
                
                               
                if(seatnumberbool[i][k] == true){
                    System.out.print("XX ");
                        continue;
                    }
                
                
                
                if(k==2){
                
                    System.out.print("  ");
                }
            
                System.out.print(seatnumberarray[i][k] + " ");
            }
            
            System.out.println();
        }
        
        System.out.print("Enter seat nummber : ");
        String seatnuminput = input.nextLine();
        
        for(int i = 0; i < seatnumberarray.length; i++){
        
            for(int k = 0; k < 3; k++){
            
                if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                
                    seatnumberbool[i][k] = true;
                }
            }
            
        }
        
        System.out.println();

        
        for(int i = 0; i<seatnumberarray.length;i++){
        
            for(int k = 0; k<3;k++){
                
                               
                if(seatnumberbool[i][k] == true){
                    System.out.print("XX ");
                        continue;
                    }
                
                
                
                if(k==2){
                
                    System.out.print("  ");
                }
            
                System.out.print(seatnumberarray[i][k] + " ");
            }
            
            System.out.println();
        }        
        
        return seatnuminput;
        
    }
    
    private static final DecimalFormat decfor = new DecimalFormat("0.00");  

    
    public static String[] calculationmethod(String destination){
        
        Scanner input = new Scanner(System.in);
        
        double price = 0.0, discount = 0.0, priceticket = 0.0;
    
        switch (destination.toLowerCase()){
        
            case "kuantan" :
                price = 19.60;
                break;
            case "kuala lumpur":
                price = 43.50;
                break;
            case "seremban":
                price = 49.00;
                break;
            case "ipoh":
                price = 63.70;
                break;
            case "alor setar":
                price = 60.50;
                break;
        }
        
        
        
        
        int categoryvalid;
        String categoryinput = "";
        
        do{
            System.out.print("\nEnter category (Kids / Adults / Senior) : ");
            categoryinput = input.nextLine();
            categoryvalid = 0;
            if(categoryinput.equalsIgnoreCase("kids")){

                discount = price * 0.70;
            }else
                if(categoryinput.equalsIgnoreCase("senior")){

                    discount = price *0.50;
                }else
                    if(categoryinput.equalsIgnoreCase("adults")){


                    }else{

                        System.out.print("Wrong input, please try again");
                        categoryvalid++;
                    }
        }while(categoryvalid != 0);
        
        priceticket = price - discount;
        
        String priceticket2 = decfor.format(priceticket);
        
        String returnvalue[] = new String[2];
        
         returnvalue[0] = priceticket2;
         returnvalue[1] = categoryinput;
        
         return returnvalue;
        
    }
    
    
    public static void busticketmethod(String date, String destination, String deptime, String price, String category, String seatnuminput ){
    
        
//        String[][] bookingdata = {}
        
        System.out.println("\nDate : " + date);
        System.out.println("Destination : " + destination);
        System.out.println("Departure Time : " + deptime);
        System.out.println("Price : RM" +price);
        System.out.println("Category : " + category);
        System.out.println("Seat number : " + seatnuminput);
        
    }
        
        


//    public static void seatnumbermethod(){
//       int num = 1;
//
//        String[] seatnumberarray = new String[10];
//        
//        for(int i = 0; i<seatnumberarray.length; i++){
//        
//            for(char alphabet = 'a'; alphabet<='c'; alphabet++){
//            
//                System.out.print(num );
//                System.out.print(alphabet );
//                
//                if(i != 9){
//                
//                System.out.print("     ");
//                }else{
//                
//                System.out.print("    ");
//                }
//                
//            }
//            System.out.println("");
//
//                num++;
//        }
//        
//        System.out.println("\n");
//        
//            
//            
//        
//        Boolean[] boolArray = new Boolean[5]; // initialize a boolean array
//        for(int i = 0; i < boolArray.length; i++) {
//           System.out.println(boolArray[i]);
//        }
//        
//    }

    public static void main(String[] args) throws ParseException {
        
        System.out.println("--------------------------------------------------");
        System.out.println("|         MATDAN'S BUS RESERVATION SYSTEM        |");
        System.out.println("--------------------------------------------------\n");

//        accessmethod();
//        
        String date = datemethod();
//        System.out.println(date);
        System.out.println("----------------------");
                
        String[] destinationinput = destinationmethod();
        
        String destination = destinationinput[0].toString();
        String deptime = destinationinput[1].toString();
        
//        System.out.println(destination);
//        System.out.println(deptime);
        String pricearray[]  = calculationmethod(destination);
//        
        String price = pricearray[0].toString();
        String category = pricearray[1].toString();
//        System.out.println(price2);
//        System.out.println(category);
//        
//        
        System.out.println("----------------------");
//                
        String seatnuminput = seatnumbermethod();
//        
//        System.out.print(seatnuminput);

        busticketmethod(date,destination, deptime, price, category, seatnuminput);

        
    }
    
}

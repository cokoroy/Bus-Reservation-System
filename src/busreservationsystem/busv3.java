/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busreservationsystem;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class busv3 {
    
    
    
    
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
    
    public static Object[] seatnumbermethod(String destination){
        
        int repeat = 0;
        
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
        
        
        Boolean[][] kuantanbool = new Boolean[10][3];
        Boolean[][] klbool = new Boolean[10][3];
        Boolean[][] ipohbool = new Boolean[10][3];
        Boolean[][] serembanbool = new Boolean[10][3];
        Boolean[][] alorsetarbool = new Boolean[10][3];
        
        String[][] categorykuantanarray = new String[10][3];
        String[][] categoryklarray = new String[10][3];
        String[][] categoryipoharray = new String[10][3];
        String[][] categoryserembanarray = new String[10][3];
        String[][] categoryalorsetararray = new String[10][3];

        
        for(int i = 0; i<seatnumberarray.length;i++){
            
            for(int k = 0; k < seatnumberarray[i].length; k++){
            
               kuantanbool[i][k] = seatnumberbool[i][k];
               klbool[i][k] = seatnumberbool[i][k];
               ipohbool[i][k] = seatnumberbool[i][k];
               serembanbool[i][k] = seatnumberbool[i][k];
               alorsetarbool[i][k] = seatnumberbool[i][k];
               
            }
        }
        
        String askuser = "", categoryinput = "";
        String seatnuminput = "";
        
        String[][] seatnamearray = new String[10][3];

        do{
            
             System.out.print("Enter category (Kids / Adults / Senior) : ");
             categoryinput = input.nextLine();
             
            //check seat for kuantan
            if (destination.equalsIgnoreCase("kuantan")){
            
                for(int i = 0; i<kuantanbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(kuantanbool[i][k] == true){
                            
                            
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
                seatnuminput = input.nextLine();

                for(int i = 0; i < kuantanbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
                            categorykuantanarray[i][k] = categoryinput;
                            kuantanbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            //check seat for KL
            if (destination.equalsIgnoreCase("kuala lumpur")){
            
                for(int i = 0; i<klbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(klbool[i][k] == true){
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
                seatnuminput = input.nextLine();

                for(int i = 0; i < klbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
                            categoryklarray[i][k] = categoryinput;
                            klbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            //check seat for ipoh
            if (destination.equalsIgnoreCase("ipoh")){
            
                for(int i = 0; i<ipohbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(ipohbool[i][k] == true){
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
                seatnuminput = input.nextLine();

                for(int i = 0; i < ipohbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
                            categoryipoharray[i][k] = categoryinput;
                            ipohbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            //check seat for seremban
            if (destination.equalsIgnoreCase("seremban")){
            
                for(int i = 0; i<serembanbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(serembanbool[i][k] == true){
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
                seatnuminput = input.nextLine();

                for(int i = 0; i < serembanbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
                            categoryserembanarray[i][k] = categoryinput;
                            serembanbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            
            //check seat for alor setar
            if (destination.equalsIgnoreCase("alor setar")){
            
                for(int i = 0; i<alorsetarbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(alorsetarbool[i][k] == true){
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
                seatnuminput = input.nextLine();

                for(int i = 0; i < alorsetarbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
                            categoryalorsetararray[i][k] = categoryinput;
                            alorsetarbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            int x = 0;
            do{
                
                x=0;

                System.out.print("Do you want buy another ticket on same destination and date? (Yes/No) : ");
                askuser = input.nextLine();
                
                if(!askuser.equalsIgnoreCase("yes") && !askuser.equalsIgnoreCase("no")){
                
                    x++;
                    System.out.println("Wrong input, please try again");
                }
                
            }while(x>0);
            
            

        
        }while(askuser.equalsIgnoreCase("yes"));
    
        
        
        System.out.println();

        Object[] returnvalue = new Object[6];

        returnvalue[0] = seatnamearray;
        returnvalue[1] = categorykuantanarray;
        returnvalue[2] = categoryklarray;
        returnvalue[3] = categoryserembanarray;
        returnvalue[4] = categoryipoharray;
        returnvalue[5] = categoryalorsetararray;
        
        return returnvalue;
        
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
        
        
        System.out.print("Enter category (Kids / Adults / Senior) : ");
        String categoryinput = input.nextLine();
        
        if(categoryinput.equalsIgnoreCase("kids")){
        
            discount = price * 0.70;
        }else
            if(categoryinput.equalsIgnoreCase("senior")){
            
                discount = price *0.50;
            }else
                if(categoryinput.equalsIgnoreCase("adults")){
                
                    discount = price;
                }else{
                
                    System.out.print("Wrong input, please try again");
                }
        
        
        
        String priceticket2 = decfor.format(discount);
        
        String returnvalue[] = new String[2];
        
         returnvalue[0] = priceticket2;
         returnvalue[1] = categoryinput;
        
         return returnvalue;
        
    }
    
    
    public static String busticketmethod(String date, String destination, String deptime, String price, String category, String[][] seatnuminput ){
    
        double finalprice = 0;
        int increment = 0, ticketnum = 1;
        String finalticketnum = "";
        
        finalprice = Double.parseDouble(price);

        //generate ticket number based on current date and time
         // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Define a format for the date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Format the current date and time using the specified format
        String ticketnumber = currentDateTime.format(formatter).replace(":", "").replace("-", "").replace(" ", "");
        

        
        for(int i = 0; i < seatnuminput.length; i++){
        
            for(int k = 0; k < 3; k++){
                
                if(seatnuminput[i][k] != null){
                    
                    finalticketnum = ticketnumber + ticketnum;
                    
                    System.out.println("--------------------------------------------------");
                    System.out.println("|                    BUS TICKET                  |");
                    System.out.println("--------------------------------------------------");
                    System.out.println("\nTicket Number : " + finalticketnum);
                    System.out.println("\nDate : " + date);
                    System.out.println("Destination : " + destination);
                    System.out.println("Departure Time : " + deptime);
                    System.out.println("Category : " + category);
                    System.out.println("Price : RM" +price);
                    System.out.println("Seat number : " + seatnuminput[i][k]);
                    
                    increment++;
                    ticketnum++;
                }
            
               
            }
        }
        
        finalprice = finalprice * increment;
        
        String strticket = decfor.format(finalprice);
        
        return strticket;
        
        
    }
    
    
    
    public static void receiptmethod() throws FileNotFoundException{
        
        
        // Get the current date n time
        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();

        
        // Format the current date and time using a specific pattern (optional)
        DateTimeFormatter dateformat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = currentDate.format(dateformat);
        DateTimeFormatter timeformat = DateTimeFormatter.ofPattern("HH:mm:ss");
        String foramttedtime = currentTime.format(timeformat);
   
        
        
        File file = new File("receipt.txt");

        // Create a file
        PrintWriter output = new PrintWriter(file);

        // Write formatted output to the file
        output.println("--------------------------------------------------");
        output.println("|                    BUS RECEIPT                  |");
        output.println("--------------------------------------------------");
        output.println("\nDate : " + formattedDate);
        output.println("Time : " + foramttedtime);


        // Close the file
        output.close();


        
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

    public static void main(String[] args) throws ParseException, FileNotFoundException {
        
        System.out.println("--------------------------------------------------");
        System.out.println("|         MATDAN'S BUS RESERVATION SYSTEM        |");
        System.out.println("--------------------------------------------------\n");

//        accessmethod();
//        
        String date = datemethod();
//        System.out.println(date);
        System.out.println("----------------------");
                
        String[] destinationinput = destinationmethod();
        
        String destination = destinationinput[0];
        String deptime = destinationinput[1].toString();
        
//        System.out.println(destination);
//        System.out.println(deptime);

//        String pricearray[]  = calculationmethod(destination);
//        String price = pricearray[0].toString();
//        String category = pricearray[1].toString();

//        System.out.println(price2);
//        System.out.println(category);
//        
//        
        System.out.println("----------------------");
//                
        Object[] arrayobject = seatnumbermethod(destination);
        
        String seatnuminput = (String) arrayobject[0];
        String[] categorykuantan = (String[]) arrayobject[1];
        String categorykl = (String) arrayobject[2];
        String categoryseremban = (String) arrayobject[3];
        String categoryipoh = (String) arrayobject[4];
        String categoryalorsetar = (String) arrayobject[5];
        
        String pricearray[]  = calculationmethod(destination, categorykuantan[] );
        String price = pricearray[0].toString();
        String category = pricearray[1].toString();
        
//        
//        System.out.print(seatnuminput);

        String finalprice = busticketmethod(date,destination, deptime, price, category, seatnuminput);

//        System.out.println(finalprice);


        receiptmethod();
    }
    
    
}

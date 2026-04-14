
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

public class busv2 {
    
    
    
    
    public static void accessmethod(){
        
        Scanner input = new Scanner(System.in);
        
        
        int validation;
        String username , password;
        
         System.out.println("Username - matdan\n"+ "Password - 123");

        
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
    
    public static String[][] seatnumbermethod(String destination){
        
            
           
        String ANSI_RESET = "\u001B[0m";
        String ANSI_YELLOW = "\u001B[31m";
        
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
        
        for(int i = 0; i<seatnumberarray.length;i++){
            
            for(int k = 0; k < seatnumberarray[i].length; k++){
            
               kuantanbool[i][k] = seatnumberbool[i][k];
               klbool[i][k] = seatnumberbool[i][k];
               ipohbool[i][k] = seatnumberbool[i][k];
               serembanbool[i][k] = seatnumberbool[i][k];
               alorsetarbool[i][k] = seatnumberbool[i][k];
            }
        }
        
        String askuser = "";
        String seatnuminput = "";
        
        String[][] seatnamearray = new String[10][3];
        
        


        do{
            

           System.out.println("                        |\n                        |\n                        v");

            System.out.println("-------------------------------------------------------------------------------------");
           
            System.out.println("\nChoose available seat");
            System.out.print(ANSI_YELLOW+"XX"+ ANSI_RESET);
            System.out.println(" is refer to not available seat");
            System.out.println("A / B - Double seat");
            System.out.println("C - Single seat\n");

            //check seat for kuantan
            if (destination.equalsIgnoreCase("kuantan")){
            
                for(int i = 0; i<kuantanbool.length;i++){

                    for(int k = 0; k<3;k++){


                        if(kuantanbool[i][k] == true){
                            
                            if(k==2)
                                System.out.print("  ");
                            
                            System.out.print(ANSI_YELLOW+"XX  "+ ANSI_RESET);
                                continue;
                            }



                        if(k==2){

                            System.out.print("  ");
                        }
                        if(i == 9 && k == 1 )
                            System.out.print(" ");
                        if(i == 9 && k == 2 )
                            System.out.print(" ");
                        
                        System.out.print(seatnumberarray[i][k] );
                        
                        if(i != 9)
                            System.out.print("  ");
                        
                        
                    }

                    System.out.println();
                }
                

                System.out.print("\nEnter seat nummber : ");
                seatnuminput = input.nextLine();

                for(int i = 0; i < kuantanbool.length; i++){

                    for(int k = 0; k < 3; k++){

                        if(seatnuminput.equalsIgnoreCase(seatnumberarray[i][k])){
                            
                            seatnamearray[i][k] = seatnumberarray[i][k];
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
                            if(k==2)
                                System.out.print("  ");
                            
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
                            
                            if(k==2)
                                System.out.print("  ");
                            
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
                            
                            if(k==2)
                                System.out.print("  ");
                            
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
                            
                            if(k==2)
                                System.out.print("  ");
                            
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
                            alorsetarbool[i][k] = true;
                        }
                    }

                }
                
            }
            
            int x = 0;
            do{
                
                x=0;

                System.out.print("Do you want buy another ticket on same category, destination and date? (Yes/No) : ");
                askuser = input.nextLine();
                
                if(!askuser.equalsIgnoreCase("yes") && !askuser.equalsIgnoreCase("no")){
                
                    x++;
                    System.out.println("Wrong input, please try again");
                }
                
            }while(x>0);
            
            System.out.println("-------------------------------------------------------------------------------------");


        
        }while(askuser.equalsIgnoreCase("yes"));
    
        
        
        System.out.println();

           
        
        return seatnamearray;
        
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
        
        
        
        String priceticket2  = decfor.format(discount);
        
        String returnvalue[] = new String[2];
        
         returnvalue[0] = priceticket2;
         returnvalue[1] = categoryinput;
        
         return returnvalue;
        
    }
    
    
    public static Object[] busticketmethod(String date, String destination, String deptime, String price, String category, String[][] seatnuminput ){
    
        double finalprice = 0;
        int increment = 0, ticketnum = 1;
        String finalticketnum = "";
        String[][] tickutnumarray = new String[10][3];
        
        finalprice = Double.parseDouble(price);

       String space = " ";

       int desrep = 32, catrep = 35, pricerep = 36;

       for(int i = 0; i < destination.length() ; i++){

           desrep--;
       }
       for(int i = 0; i < category.length() ; i++){

           catrep--;
       }
       for(int i = 0; i < price.length() ; i++){

           pricerep--;
       }


        
        //generate ticket number based on current date and time
         // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Define a format for the date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Format the current date and time using the specified format
        String ticketnumber = currentDateTime.format(formatter).replace(":", "").replace("-", "").replace(" ", "");
        
        int destinationlength = destination.length();
        
        for(int i = 0; i < seatnuminput.length; i++){
        
            for(int k = 0; k < 3; k++){
                
                if(seatnuminput[i][k] != null){
                    
                    finalticketnum = ticketnumber + ticketnum;
                    
                    System.out.println("--------------------------------------------------");
                    System.out.println("|                    BUS TICKET                  |");
                    System.out.println("--------------------------------------------------");
                    System.out.println("|                                                |");
                    System.out.println("|  Ticket Number : " + finalticketnum + "               |");
                    System.out.println("|                                                |");
                    System.out.println("|  Date : " + date + "                             |");
                    System.out.print("|  Destination : " + destination);
                    for(int x = 0; x < desrep ; x++){
                        System.out.print(space);
                    }
                    System.out.print("|");
                    System.out.println("\n|  Departure Time : " + deptime+ "                      |");
                    System.out.print("|  Category : " + category);
                    for(int x = 0; x < catrep ; x++){
                        System.out.print(space);
                    }
                    System.out.print("|");
                    System.out.print("\n|  Price : RM" +price);
                    for(int x = 0; x < pricerep ; x++){
                        System.out.print(space);
                    }
                    System.out.print("|");
                    System.out.println("\n|  Seat number : " + seatnuminput[i][k]+ "                              |");
                    System.out.println("--------------------------------------------------\n");
                    
                    
                    tickutnumarray[i][k] = finalticketnum;
                    
                    increment++;
                    ticketnum++;
                }
            
               
            }
        }
        
        finalprice = finalprice * increment;
        
        String strticket = decfor.format(finalprice);
        
        Object[] arrayObjects = new Object[2];

         arrayObjects[0] = strticket;
         arrayObjects[1] = tickutnumarray;
         
        return arrayObjects;
        
        
    }
    
    
    
    public static void receiptmethod(String ticketprice, String[][] ticketnumarray) throws FileNotFoundException{
        
        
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
        output.print("Ticket number : ");
        
        for(int i = 0; i < ticketnumarray.length; i++){
        
            for(int k = 0; k < 3; k++){
                
                if(ticketnumarray[i][k] != null){
                    
                    output.println( ticketnumarray[i][k]);
                    output.print( "                ");
                    
                }
            
               
            }
        }
        
         output.println("\nDate : " + formattedDate);
        output.println("Time : " + foramttedtime);
        output.println("Total price : RM" + ticketprice);
        output.println("--------------------------------------------------");

        // Close the file
        output.close();


        
    }


    public static void main(String[] args) throws ParseException, FileNotFoundException {
        
        System.out.println("--------------------------------------------------");
        System.out.println("|         MATDAN'S BUS RESERVATION SYSTEM        |");
        System.out.println("--------------------------------------------------");

        accessmethod();
        
        System.out.println("--------------------------------------------------");
        System.out.println("                        |\n                        |\n                        v");
        System.out.println("--------------------------------------------------");
        String date = datemethod();
        System.out.println("--------------------------------------------------");
        System.out.println("                        |\n                        |\n                        v");
        
        String[] destinationinput = destinationmethod();
        
        String destination = destinationinput[0];
        String deptime = destinationinput[1].toString();
        

        String pricearray[]  = calculationmethod(destination);
     
        String price = pricearray[0].toString();
        String category = pricearray[1].toString();
      
        System.out.println("\n--------------------------------------------------");
        String[][] seatnuminput = seatnumbermethod(destination);
        
    
        System.out.println("                        |\n                        |\n                        v");

        

        Object[] busticket = busticketmethod(date,destination, deptime, price, category, seatnuminput);

        String ticketprice = (String) busticket[0];
        String[][] ticketnumarray = (String[][]) busticket[1];

        receiptmethod(ticketprice,ticketnumarray);
    }
    
    
}

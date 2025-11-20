import java.util.*;
class Swiggy
{
    static Scanner sc=new Scanner(System.in);
    public static void main(String[]args)
    {
        System.out.println("Welcome Buddy...");
        System.out.println("Pasikithaaa...?");
        System.out.println("Select Your Hotel");
        System.out.println("1. Pandia's\n2. A2B\n3. Thalapakatti\n4. Amma Canteen");
        int a=sc.nextInt();
        
        switch (a){
            case 1:{
                System.out.println("\tMenu");
                System.out.println("1. Mutton Biriyani - 380 RS\n2. Chicken Biriyani - 250 RS\n3. Prawn Biriyani - 420 RS\n4. Fish Biriyani - 390 RS");
                int food=sc.nextInt();
                
                switch(food){
                    case 1:{//MB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*340);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Mutton Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                                break;

                            }
                        
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Mutton Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//MB
                switch(food){
                    case 2:{//CB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*250);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Chicken Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Chicken Biryani");

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//CB
                    switch(food){
                    case 3:{//PB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*420);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order "+qat+" Prawn Biryani....");
                                System.out.println("Your Order placed");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Prawn Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}
                    switch(food){
                    case 4:{//FB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*390);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Fish Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Fish Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                        
                       

                    }}
                    break;}
                break;}//Pandias
           
           
           
            case 2:{//A2B
                System.out.println("\tMenu");
                System.out.println("1. Full Meals - 190 RS\n2. Veg Biriyani - 190 RS\n3. Curd Rice - 160 RS\n4. Gilli Biriyani - 250 RS");
                int food=sc.nextInt();
                
                switch(food){
                    case 1:{//FM
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*190);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Full Meals");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                                break;

                            }
                        
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Mutton Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//MB
                switch(food){
                    case 2:{//CB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*190);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Veg Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Chicken Biryani");

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//CB
                    switch(food){
                    case 3:{//PB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*160);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order "+qat+" Curd Rice");
                                System.out.println("Your Order placed");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Curd Rice");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}
                    switch(food){
                    case 4:{//FB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*250);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Gilli Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Gilli Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                        
                       

                    }}
                break;}}//A2B



            case 3:
                {
                System.out.println("\tMenu");
                System.out.println("1. Mutton Biriyani - 380 RS\n2. Chicken Biriyani - 250 RS\n3. Prawn Biriyani - 420 RS\n4. Fish Biriyani - 390 RS");
                int food=sc.nextInt();
                
                switch(food){
                    case 1:{//MB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*340);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Mutton Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                                break;

                            }
                        
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Mutton Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//MB
                switch(food){
                    case 2:{//CB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*250);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Chicken Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Chicken Biryani");

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//CB
                    switch(food){
                    case 3:{//PB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*420);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order "+qat+" Prawn Biryani....");
                                System.out.println("Your Order placed");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Prawn Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}
                    switch(food){
                    case 4:{//FB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*390);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Fish Biryani");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Fish Biryani");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                        
                       

                    }}
                break;}}//Thalapakatti


            case 4:{
                //Amma Canteen
            
                System.out.println("\tMenu");
                System.out.println("1. Idly - 30 RS\n2. Dosa - 50 RS\n3. Vada - 10 RS\n4. Pongal - 70 RS");
                int food=sc.nextInt();
                
                switch(food){
                    case 1:{//MB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*30);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Idly");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                                break;

                            }
                        
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+"Idly");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//MB
                switch(food){
                    case 2:{//CB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*50);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Dosa");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Dosa");

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}//CB
                    switch(food){
                    case 3:{//PB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*10);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order "+qat+" Vada....");
                                System.out.println("Your Order placed");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Vada");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                       

                    }}
                    break;}
                    switch(food){
                    case 4:{//FB
                        System.out.println("Enter Quantity :");
                        int qat=sc.nextInt();
                        System.out.println("Your Total Amount is :"+qat*70);
                        System.out.println("Do you want to continue ?");
                        System.out.println("1. Yes\n2. No");
                        int pay=sc.nextInt();
                        
                        switch(pay){
                        case 1:{
                            System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");
                            int otp=sc.nextInt();
                            if(otp==1){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Pongal");
                                System.out.println("Select yout Payment Gateway\n1. Gpay\n2. Phonepe");break;

                            }
                        
                            
                            
                            else if(otp==2){
                                int otp1=(int)(Math.random()*9999)+9999;
                                System.out.println("Enter Your OTP :");
                                System.out.println(otp1);
                                int userotp=sc.nextInt();
                                String msg=(otp1==userotp)? "Verification Success":"Invalid OTP";
                                System.out.println(msg);
                                System.out.println("Processing Your order....");
                                System.out.println("Your Order placed "+qat+" Pongal");

                            }
                            else{

                            }
                        break;}
                        case 2:System.out.println("Order Cancelled");
                        
                       

                    }}
                break;}}
        }
    }
}
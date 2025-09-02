import java.util.Scanner;
public class Season {
    public static void main(String[] args){
        String season, month;
        //int monthNo ;
        System.out.println("Choose your month no");
        Scanner sc = new Scanner(System.in);
        
        int monthNo = sc.nextInt();
            switch(monthNo){
                case 1:
                    month = "January" ;
                    break;
                case 2:
                    month = "February" ;
                    break;
                case 3:
                    month = "March" ;
                    break;
                case 4:
                    month = "April" ;
                    break;
                case 5:
                    month = "May" ;
                    break;
                case 6:
                    month = "June" ;
                    break;
                case 7:
                    month = "July" ;
                    break;
                case 8:
                    month = "August" ;
                    break;
                case 9:
                    month = "Septembar" ;
                    break;
                case 10:
                    month = "Octobar" ;
                    break;
                case 11:
                    month = "Navembar" ;
                    break;
                case 12:
                    month = "Decembar" ;
                    break;
                default:
                    month = "Bogus";
                     break;    
            }
            
            //System.out.println("Choose your month no");
            
           System.out.println("your month is:- "+month); 
           if(monthNo == 12 || monthNo == 1 || monthNo==2)
            season ="Winter";
           else if(monthNo == 3 || monthNo == 4 || monthNo==5)
            season ="Spring";
        else if(monthNo == 6 || monthNo == 7 || monthNo==8)
            season ="Summer";
        else if(monthNo == 9 || monthNo == 10 || monthNo == 11)
            season ="Autumn";
        else
            season ="Bogus";
        System.out.println(month +" is in " +season +" season");
 
            
            



        }
         
        //System.out.println("Choose your month no");

    
}

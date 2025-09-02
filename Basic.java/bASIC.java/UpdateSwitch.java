package LOOP.java.bASIC;
public class UpdateSwitch {
    public static void main (String[] args){
        String dayName = "sunday";
        String Result = "";
        switch (dayName) {
            case "saturday","sunday" -> Result ="8am";//here we call the result 
            case "monday","tuesday" -> Result ="6am"; //in this case dont need break  
            case "friday" -> Result ="7am"; // -> play role as break
            default -> Result = "5am";
        }
        System.out.println("for" + dayName + "alarm will ring at " + Result );

    }
    
}

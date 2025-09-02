package LOOP.java.bASIC;
public class SwitchExample {
    public static void main(String[] args) {
        int day = 3;
        String dayName;
        String day_Type;

        switch (day) {
            case 1:
                dayName = "Monday";
                day_Type = "roseday";
                break;
            case 2:
                dayName = "Tuesday";
                day_Type = "teddyday";
                break;
            case 3:
                dayName = "Wednesday";
                day_Type = "humpday";
                break;
            case 4:
                dayName = "Thursday";
                day_Type = "kissday";
                break;
            case 5:
                dayName = "Friday";
                day_Type = "hugday";
                break;
            case 6:
                dayName = "Saturday";
                day_Type = "movieday";
                break;
            case 7:
                dayName = "Sunday";
                day_Type = "chuttiday";
                break;
            default:
                dayName = "Invalid day";
                day_Type = "unknown";
        }

        System.out.println(dayName + "is a " + day_Type);
    }
}

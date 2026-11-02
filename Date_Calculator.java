import java.util.Scanner;
public class Date_Calculator
{
    int dayNumber, year, n;
    static boolean isLeapYear(int y){
        return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0); 
    }
    void input(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Day Number (1-366): ");
        dayNumber = sc.nextInt();
        
        System.out.println("Enter Year (yyyy): ");
        year = sc.nextInt();
        
        System.out.println("Enter Days After (n): ");
        n = sc.nextInt();
    }
    void calculate(){
        int days[] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        if(isLeapYear(year)) days[1] = 29;
        int month = 0;
        while(dayNumber > days[month]){
            dayNumber -= days[month];
            month++;
        }
        int day = dayNumber;
        System.out.println(day + " " + months[month] + " " + year);
        day += n;
        while(day > days[month]){
            day -= days[month];
            month++;
            if(month == 12){
                month = 0;
                year++;
                days[1] = isLeapYear(year) ? 29 : 28;
            }
        }
        System.out.println("Days after " + n + " days: " + day + " " + months[month] + " " + year);
    }
    public static void main(String args[]){
        Date_Calculator obj = new Date_Calculator();
        obj.input();
        obj.calculate();
    }
}
public class LeapYear {
    void isLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println("Leap Year: " + year);
        }
        else {
            System.out.println("Not a leap year: " + year);
        }
    }
    public static void main(String[] args) {
        LeapYear obj = new LeapYear();
        obj.isLeapYear(1990);
        obj.isLeapYear(2000);

    }
}

import java.util.Scanner;
public class Ticket_booking {
    static String Seats[][]=new String[9][6];
    static void View()
    {
        System.out.println();
        for (int i = 0; i < 9; i++) 
        {
            for (int j = 0; j < 6; j++) 
            {
                System.out.print(Seats[i][j]+"  ");
            }    
            System.out.println("\n");
        }
        try (Scanner get = new Scanner(System.in)) {
            System.out.print("Want to book tickets:");
            String choice = get.nextLine();
            if(choice.equals("Yes"))
            {
                booking();
            }
            else
            {
                System.out.println("Thanks for your Visit.");
            }
        }
    }
    static void booking()
    {
        try (Scanner get = new Scanner(System.in)) {
            System.out.print("Select your row(1-9):");
            int T_row = get.nextInt();
            T_row -= 1;
            System.out.print("Select your seat(1-6):");
            int T_col = get.nextInt();
            T_col -= 1;

            if (Seats[T_row][T_col].equals("Available"))
            {
                Seats[T_row][T_col] = " booked  ";
                System.out.println("Your Tickets booked.");
            }
            else
            {
                System.out.println("Seat is not Available.");
            }

            View();
        }
    }
    Ticket_booking()
    {
        for (int i = 0; i < 9; i++) 
        {
            for (int j = 0; j < 6; j++) 
            {
                Seats[i][j]="Available";
            }    
        }
    }
    public static void main(String[] args) 
    {
        Ticket_booking Gurunatha= new Ticket_booking();
        Scanner get = new Scanner(System.in);
        System.out.print("Want to book Movie Tickets: ");
        String choice=get.nextLine();
        if(choice.equals("Yes")) 
            View();
        else
            System.out.println("Thanks for your Visit"); 
         
    }
}
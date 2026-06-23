import java.util.*;
class BusBooking{
  public static void main(String[] a){
    // (Scanner resources are not managed here because this is a simplified console example.)
    int R=9,C=6; String[][] s=new String[R][C];
    for(int i=0;i<R;i++)for(int j=0;j<C;j++)s[i][j]="A";
    Scanner sc=new Scanner(System.in);
    for(;;){
      for(int i=0;i<R;i++){
        for(int j=0;j<C;j++)System.out.print(s[i][j]+" ");
        System.out.println();
      }
      System.out.print("Book? (1=yes 0=no): ");
      if(!sc.hasNextInt()){ sc.nextLine(); continue; }
      int ch=sc.nextInt();
      if(ch==0)break;
      System.out.print("Row(1-9) Seat(1-6): ");
      int r=sc.nextInt()-1,c=sc.nextInt()-1;
      if(r<0||r>=R||c<0||c>=C){ System.out.println("Invalid seat"); continue; }
      if(s[r][c].equals("A")){ s[r][c]="B"; System.out.println("Booked"); }
      else System.out.println("Already booked");
    }
  }
}

 

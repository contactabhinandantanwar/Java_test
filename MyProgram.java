import java.util.Scanner;

public class MyProgram{
  public static void main (String[] args){
    System.out.println("What is your Name : ");
    
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();
    System.out.println("Hello, " + name + "!!");
    sc.close();
  }
}

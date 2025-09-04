import java.util.Scanner;

public class MyProgram{
  public static void main (String[] args){

    
    Scanner sc = new Scanner(System.in);
    System.out.println("What is your Name : ");
    String name = sc.nextLine();


    System.out.println("Hello, " + name + "!!");
    sc.close();
  }
}

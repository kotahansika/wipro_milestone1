package wipro;

public class argument {
  public static void main(String[] args) {
	  if (args.length > 0) {
          System.out.println("Welcome " + args[0]);
      } else {
          System.out.println("Please pass a command line argument");
      }
  }
}

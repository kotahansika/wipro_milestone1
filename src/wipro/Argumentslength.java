package wipro;

public class Argumentslength {
   public static void main(String[] args) {
	   if(args.length == 2) {
		   System.out.println(args[0] + " Technologies " +args[1]);
	   }else {
		   System.out.println("Please pass two arguments in command line");
	   }
   }
}

    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) throws Exception {
            // TODO: Uncomment the code below to pass the first stage
            Scanner sc = new Scanner(System.in);

            while(true){
                System.out.print("$ ");
                
                String input = sc.next();

                if(input.equals("exit")){
                    break;
                }
                if(input.equals("echo")){
                    sc.next();
                    String printStatement = sc.nextLine();
                    System.out.print(printStatement);
                }

                System.out.println(input + ":" + " " + "command not found");

            }
            
        }
    }

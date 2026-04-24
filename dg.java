import java.util.*;
public class dg {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        Random rm = new Random();
        
        int numofdice;
        int total = 0;
        int roll;

        System.out.println("enter # of dice");
        numofdice = sc.nextInt();
        if (numofdice > 0) {
            for (int i = 0; i < numofdice; i++ ) {
                
                roll = rm.nextInt(1 ,7);
                rolling(roll);
                System.out.println("roll : " + roll);
                total += roll;     
            
        } 
        } else {
            System.out.println("# of dice should be greater than 0");
        }
        System.out.println("TOTAL : " + total);
    sc.close();
    }
    static void rolling( int roll) {
        String roll1 = """
                ------
                |      |
                |   ●  |
                |      |
                ------
                """; 
        String roll2 = """
                ------
                |   ●  |
                |      |
                |   ●  |
                ------
                """; 
        String roll3 = """
                ------
                |   ●  |
                |   ●  |
                |   ●  |
                ------
                """; 
        
        String roll4 = """
                ------
                | ●  ● |
                |      |
                | ●  ● |
                ------
                """;
        
        String roll5 = """
                ------
                | ●  ● |
                |   ●  |
                | ●  ● |
                ------
                """;
        
        String roll6 = """
                ------
                | ●  ● |
                | ●  ● |
                | ●  ● |
                ------
                """;
    
    switch(roll) {
        case 1 -> System.out.println(roll1); 
        case 2 -> System.out.println(roll2);
        case 3 -> System.out.println(roll3);
        case 4 -> System.out.println(roll4);
        case 5 -> System.out.println(roll5);
        case 6 -> System.out.println(roll6);
    }
    }
}

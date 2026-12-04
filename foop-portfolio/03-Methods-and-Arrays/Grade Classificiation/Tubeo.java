import java.util.Scanner;

void main(){
    Scanner in = new Scanner(System.in);
    
    System.out.print("How many grades will you input?");
    int numberGrades = in.nextInt();
    int[] grades = new int[numberGrades];
    
    int pass = 0;
    int fail = 0;
    
    for(int i = 0; i < numberGrades; i++){
        System.out.printf("Enter grade %d: ", i+1);
        grades[i] = in.nextInt();
        if (grades[i] >= 75){
            pass++;
        } else {
            fail++;
        };
        

    }
    System.out.println("Results:");
    System.out.printf("Pass: %d%n", pass);
    System.out.printf("Fail: %d%n", fail);
}
package Recursion;

public class RecursionPractice{
    

    // public static void main(String[] args) {

    //     countDown(10);
        
    // }

    //Starting with n
    //Prints each integer on a new line until it reaches 0
    //At which point it prints Blastoff!
    //You may not use a loop
    public static void countDown(int n){
        System.out.println(n);
        //Base case n== 0
        if (n==0){
            System.out.println("Blastoff!");
        }else{//Recursive case n > 0, so we move towards the base case and call again
            countDown(n-1);
        }



    }

}
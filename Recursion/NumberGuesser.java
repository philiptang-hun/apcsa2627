package Recursion;

import java.util.Scanner;
public class NumberGuesser {
    int high;
    int low;
    Scanner s;
    int guesses;


    int answer = 99;

    public static void main(String[] args) {
        NumberGuesser n = new NumberGuesser();
        n.guess(n.high, n.low);
    }

    public NumberGuesser(){
        s = new Scanner(System.in);
        System.out.println("Welcome to number guesser! What is the low range for your number?");
        low = s.nextInt();
        System.out.println("What is the High range for your number?");
        high = s.nextInt();
        System.out.println("Ok! Now think of a number between " + low + " and " + high + ". ");
        guesses = 0;


    }

    //Guesses the number, polls the users for feedback, then tries again until it gets the number. 
    //Returns either the final number, or -1 if there is an issue
    public int guess(int high, int low){

        if(low >= high){
            System.out.println("This doesn't make sense, did you change numbers?");
            return -1;
        }
        int mid = (high + low)/2;
        System.out.println("I Guess " + mid);
        guesses++;
        
        String ans;
        do{
            System.out.println("Higher (h), Lower (l), or Correct? (c)");
            ans = s.next();
        }while(!(ans.equals("c") || ans.equals("h") || ans.equals("l")));
        if(ans.equals("c")){
            System.out.println("Yay I got it");
            System.out.println("It took me " + guesses + " tries");
            return mid;
        }else if(ans.equals("h")){
            System.out.println("Higher? ok...");
            return guess(high, mid+1);
        }else{
            System.out.println("Lower? ok...");
            return guess(mid-1, low);
        }
    }
}

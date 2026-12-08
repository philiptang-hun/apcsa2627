import java.util.Arrays;
public class MovieRater {

    public static void main(String[] args) {
        Movie m1 = new Movie("Interstellar", "Someone goes to space.", 95);
        Movie m2 = new Movie("Hunger Games", "Kids are sent to die", 90);
        Movie m3 = new Movie("Spiderman", "High school student became a spider", 89);
        Movie m4 = new Movie("The Odyssey", "Odysseus goes on a journey", 75);
        Movie m5 = new Movie("Inception", "Stealing Dreams", 5);

        Movie[] movies = {m1, m2, m3, m4, m5};

        System.out.println("a".compareTo("b"));
        // System.out.println(Arrays.toString(movies));
        // sortMovies(movies);
        //  System.out.println(Arrays.toString(movies));

       // System.out.println(isPalindrome("abcddcba"));

    }

    public static void sortMovies(Movie[] arr){

      //Selection SORT*****************************  
     //Iterate through each index of the array
        Movie m;
        for(int i = 0; i < arr.length; i++){
            m = arr[i];
            int mIndex = i;
            //Searching for smallest remaing value
            for(int j = i+1; j <arr.length; j++){
                if(arr[j].compareTo(m) < 0){
                    mIndex = j;
                    m = arr[j];
                }
            }
            
            arr[mIndex] = arr[i];
            arr[i] = m;
            //smallest remaing value is min, located at mIndex
            
        }

    }

    public static boolean isPalindrome(String str, int low, int high){
        if (low >= high) // Base case: 0 or 1 character left
        {
            return true;
        }
        if (!str.substring(low, low + 1).equals(str.substring(high, high + 1)))
        {
            return false;
        }
        return isPalindrome(str, low + 1, high - 1);
    }

    // public static boolean isPalindrome(String str){
    //     if (str.length() <= 1) // Base case: 0 or 1 character left
    //     {
    //         return true;
    //     }
    //     if (!str.substring(0, 1).equals(str.substring(str.length() -1)))
    //     {
    //         return false;
    //     }
    //     return isPalindrome(str.substring(1,str.length()-1));
    // }
    
}

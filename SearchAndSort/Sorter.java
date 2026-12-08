public class Sorter{
//     public static void main(String[] args){

// //        String test = "Test";


//         int[] myArray = {3, -18, 146, 88, 13, 146, -10001, 49321, 1110101};
        

//         String out = "{ ";
//         for(int i = 0; i < myArray.length; i++){
//             out += myArray[i]+",";
//         }
//         out += " }";
//         System.out.println(out);

//         String[] arr = {"cat", "bird", "FISH", "Horse", "gIrAfFe", "tiger"};

//         //Selection
//         //For Each Index of the Array
//         for(int i = 0; i < arr.length; i++){
//             //FIND THE SMALLEST ELEMENT
//             String low = arr[i];
//             int mIndex = i;
//             for(int j = i+1; j<arr.length;j++){
//                 if(arr[j].compareTo(low) < 0){
//                     low = arr[j];
//                     mIndex = j;
//                 }
//             }
//             arr[mIndex] = arr[i];
//             arr[i] = low;

//         }

//         for(String animal : arr){
//             System.out.println(animal);
//         }



//         //Insertion Sort

//         for(int i = 1; i < arr.length; i++){
//             String temp = arr[i];
//             int j = i-1;
//             //Move backwards until we see a smaller element, or the start of the arry
//             while(j >= 0 && arr[j].compareTo(temp) > 0){
//                 arr[j+1] = arr[j];
//                 j--;
//             }
//             arr[j+1] = temp;
//         }
        
// //INSERTION SORT***************************************************
          
//         int len = myArray.length;
        
//         //Starting with the second item, iterate through the array
//         for(int i = 1; i < len; i++){
//             int temp = myArray[i];
//             int j = i-1;
            
//             //Loop through elements to the LEFT of the current item
//             //stopping when we see an item that comes BEFORE the current item
//             while(j>=0 && myArray[j]>temp){
//                 //Move each element to the right as we pass it
//                 myArray[j+1] = myArray[j];
//                 j--;    
//             }
//             myArray[j+1] = temp;
            
//         }
        
// // **********************************************************************



    //   //Selection SORT*****************************  
    //  //Iterate through each index of the array
    //     for(int i = 0; i < myArray.length; i++){
    //         int min = myArray[i];
    //         int mIndex = i;
    //         //Searching for smallest remaing value
    //         for(int j = i+1; j <myArray.length; j++){
    //             if(myArray[j] < min){
    //                 min = myArray[j];
    //                 mIndex = j;
    //             }
    //         }
            
    //         myArray[mIndex] = myArray[i];
    //         myArray[i] = min;
    //         //smallest remaing value is min, located at mIndex
            
            
        
//     //     //Locate the matching element for that index(min/max)
//     //     //Swap
//     //     }
//     //     //********************
//         out = "{ ";
//         for(int i = 0; i < myArray.length; i++){
//             out += myArray[i]+",";
//         }
//         out += " }";
//         System.out.println(out);
        
    

//     }
}
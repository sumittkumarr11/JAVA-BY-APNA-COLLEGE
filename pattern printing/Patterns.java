// *****
// *****
// *****
// *****

// import java.util.*;

// public class Patterns {
//     public static void main (String args[]){
//         int n = 4;
//         int m = 5;
//         for (int i = 1; i <= n; i++){
//             for (int j = 1; j <= m; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }
    



// 1
// 0 1
// 1 0 1
// 0 1 0 1
// 1 0 1 0 1

//  import java.util.*;

// public class Patterns {
//     public static void main (String args[]){
//         int n = 5;

//         for (int i = 1; i <= n; i++){
//             for (int j = 1; j <= i; j++){
//                 int sum = i+j;
//                 if (sum % 2 == 0){
//                     System.out.print("1 ");
//                 } else{
//                     System.out.print("0 ");
//                 }
//             }
//             System.out.println();
//         }
        
//         }
//     }




// Butterfly pattern 

// *             * 
// * *         * *      
// * * *     * * * 
// * * * * * * * *
// * * * * * * * *
// * * *     * * * 
// * *         * * 
// *             * 

//  import java.util.*;

// public class Patterns {
//     public static void main (String args[]){
//         int n = 4;
//         for ( int i = 1; i<= n; i++){
//             for ( int j = 1; j<= i; j++){
//                 System.out.print("*");
//             }
//             int spaces = 2 * (n-i);
//             for (int j=1; j<=spaces;j++){
//                 System.out.print(" ");
//             }

//             for (int j = 1; j<=i; j++){
//                 System.out.print("*");
//             }
//       System.out.println();
//         }


//          for ( int i = n; i>=1; i--){
//             for ( int j = 1; j<= i; j++){
//                 System.out.print("*");
//             }
//             int spaces = 2 * (n-i);
//             for (int j=1; j<=spaces;j++){
//                 System.out.print(" ");
//             }

//             for (int j = 1; j<=i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//             }

//     }
// }
        



//       *
//     * * *
//   * * * * *
// * * * * * * *
// * * * * * * *
//   * * * * *
//    * * *
//      *


// import java.util.*;


// public class Patterns {
//     public static void main (String args[]){

//         int n = 4;
//         for (int i =1; i <= n; i++){
//             for ( int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }

//             for ( int j = 1; j <= 2*i-1; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//          for (int i = n; i >= 1; i--){
//             for ( int j = 1; j <= n-i; j++){
//                 System.out.print(" ");
//             }

//             for ( int j = 1; j <= 2*i-1; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }


    
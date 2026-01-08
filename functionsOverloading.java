import java.util.Scanner;
public class functionsOverloading {
    // public static int sum(int a , int b){
    //     return  a + b;
    // }

    // public static int sum(int a,  int b , int c){
    //  return a+ b + c;   
    // }

    // public static void main(String[] args) {
    //     System.out.println(sum(3 , 5));
    //     System.out.println(sum(12, 4,7));
    // }


    // public static int sum(int a , int b){
    //     return a + b ; 
    // }

    // public static float sum(float a , float b){
    //     return a + b;

    // }

    // public static void main(String[] args) {
    //     System.out.println(sum(12, 45));

    //     System.out.println(sum(3.4f,5.6f));
    // }



            /////////////////// check if number or not //////////////
           
            // public static void PrimeNumber(){
            //         Scanner sc = new Scanner(System.in);
            //         System.out.println("Enter the prime number: ");
            //         int num =sc. nextInt();

            //         boolean isPrime = true;

            //             if(num <= 1){
            //                 isPrime = false;
            //             }

            //         for(int i = 2; i<=num/2; i++){
            //             if (num % i ==0) {
            //                 isPrime = false;
            //                 break;
            //             }
                            
            //             }
                        
            //             if(isPrime)
            //                 System.out.println("Number is Prime: ");
            //             else
            //                 System.out.println("Number is Not Prime");

            //         }


            


            // public static void main(String[] args) {
                

            //  PrimeNumber();







            public static boolean isPrime(int n){
                
                for(int i = 2; i<=Math.sqrt(n); i++){
                    if (n == 2) {
                        return true;
                        
                    }

                    if (n % i == 0) {
                return false;
                    
                    }
                }
                return true;

            
            }

            public static void primesInRange(int n){
                for(int i= 2; i<=n;i++){
                  if (isPrime(i)) {
                    
                    System.out.print(i + " ");
                  }  
                }

                System.out.println();
            }

            public static void main(String args[]){
                primesInRange(100);
            }



}

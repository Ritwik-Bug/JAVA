public class bitwise{
    public static void main(String args[]){
      // MSB=most significant bit tells us negative or +ve
      // 1=-ve 0=+ve

      // LSB=least significant bit tells us odd or even
      // n & 1 == 1(Odd)

      
      // int f=67;
      // if((f & 1)==1){
      //   System.out.println("Is odd");
      // }
      // else{System.out.println("is even");}

      // which is not dublicate in array
      // any number XOR with it gives zerooo
      // kk^0=kk
      // kk^kk=0
      // int array[]={3,6,7,6,7};
      // int kk=0;
      // for(int i=0;i< array.length;i++){
      //   kk=kk^array[i];
      // }
      // System.out.println(kk);

      // NEGATIVE NUMBERS
      // int array[]={-2,3,2,4,-5,5,-4};
      // int count=0;
      //  for(int i=0;i< array.length;i++){
      //    count=count+array[i];
      // }
      // System.out.println(count);

      // Every number is appearing 3 times
      int array[]={2,2,3,2,7,7,8,7,8,8};
      

      // FIND the ith bit of the number
      // 0101
      // int n=5;
      // int pos=2;
      // int bitmask=1<<pos;
      // if((bitmask & n)==0){
      //       System.out.println("bit was zero");
      //   }
      //   else{
      //       System.out.println("Bit was one");
      //   } 

    

        // SETBIT
        // int Newnumber= bitMask | n;
        // System.out.println(Newnumber);

        // CLEARBIT
        // int NotbitMask=~(bitMask);
        // int Newnumber= NotbitMask & n;
        // System.out.println(Newnumber);

        // UPDATE BIT
      
    }
    
}
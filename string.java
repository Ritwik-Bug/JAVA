// METHODS
// STRINGS in java are immutable 
// Means agar memory m string bnadi toh it cant be changed 
// we cant delete or add if we want to do this we have to make a new string
// Yeh nai string bnane k process time taking hota h 
// Isliye more optimized java ki class ki need hui toh phir string builder bnana pada

public class string {
     public static void main(String[] args) {
//    STRING= sequence of characters 
     //    String name="Ritwik"; 
     // //    int length=name.length();
     // //    System.out.println(length);
     // //    char c=name.charAt(3);
     // System.out.println(name.charAt(2));
     // //    System.out.println(c);
     // //    String name2="RITWIK";

     // //    TO check equality of string
     // //    System.out.println(name.equals(name2));

     // //     Ignore chota h ya bada
     // //    System.out.println(name.equalsIgnoreCase(name2));

     // // SUBSTRING
     // String substring=name.substring(2,5);
     // System.out.println(substring);

     // String str1="siuuu";
     // String str2="hello";

     // System.out.println('s'+0);
     // System.out.println('h'+0);

     // int i=str1.compareTo(str2);
     // int j=str2.compareTo(str1);

     // System.out.println(i);
     // System.out.println(j);

     // // String name1="OKOK";
     // // String name2="OKOK";
     // // System.out.println(name1==name2); this will give true

     // String name1=new String("okok");
     // String name2=new String("okok");
     // // System.out.println(name1==name2); This one gives false
     // System.out.println(name1.equals(name2));

     // float t=23.455543f;
     // System.out.printf("%.2f",t);
     // System.out.println("b" + "a");

     // for(int k=0;k<26;k++){
     //      char ch=(char)('a'+k);
     //      System.out.print(ch);
     // }

     String e="abcdcba";
     int start=0;
     int end=e.length()-1;
     while(start<end){
          if(e.charAt(start)==e.charAt(end)){
               start++;
               end--;
          }
          else{
                System.out.println("String is not palindrome");
                return;
          }
     }
     System.out.println("String is palindrome");
     }
}





// STRINGS in java are immutable 
// Means agar memory m string bnadi toh it cant be changed 
// we cant delete or add if we want to do this we have to make a new string
// Yeh nai string bnane k process time taking hota h 
// Isliye more optimized java ki class ki need hui toh phir string builder bnana pada
public class Stringbuilder {
    public static void main(String[] args) {

        StringBuilder sb=new StringBuilder("Ritwik");
//         System.out.println(sb);

//         System.out.println(sb.charAt(0));
        
//         sb.setCharAt(2, 'p');
//         System.out.println(sb);

// sb.insert(2, 't');
// System.out.println(sb);

for (int i =0; i <sb.length()/2 ; i++) {
    int front=i;
    // 6-1-0=5
    int back=sb.length()-1-i;

    char frontChar=sb.charAt(front);
    char backChar=sb.charAt(back);

    sb.setCharAt(front, backChar);
    sb.setCharAt(back, frontChar);
}
System.out.print(sb);
    }
}

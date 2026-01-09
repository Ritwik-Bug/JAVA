public class Two{
    public static void main(String[] args) {
        int[] arr={1,2,3,2,1};
int i=0;
int j=arr.length-1;

while(i<j){
    if(arr[i]!=arr[j]){
        System.out.println("NO");
        return;
    }
    else{
i++;
j--;
    }
}
System.out.println("YES");
    }
}
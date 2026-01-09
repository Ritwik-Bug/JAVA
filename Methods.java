    public class Methods {
        public static void main(String[] args) {
            int a[]={2,46,76,4,2};
            sumOfArray(a); 

            System.out.println(sum(6.3f,7.5f)); 

        System.out.println(hehe("chuut"));

        System.out.println(isPrime(29));

        }

        public static void sumOfArray(int a[]){
            int sum=0;
            for(int i=0;i<a.length;i++){
                sum+=a[i];
            }
            System.out.println(sum);}

            public static int sum(int a,int b){
                return a+b;
            }
            public static float sum(float a,float b){
                return a+b;
            }
            public static String hehe(String str){
                return str.toUpperCase().replaceAll("CHUUT", "boba");
            }
            public static boolean isPrime(int x){
                
                if(x<=1) return false;

                for(int i=2;i<x;i++){
                    if(x % i==0){
                        return false;
                    }
                }
                return true;
            } 
    }



package binary;

public class binaryPractice {
    public static void main(String[] args) {
        int num = 5;
        System.out.println(Integer.toBinaryString(num));
        int a=2;
        int b=4;
         System.out.println(Integer.toBinaryString(a));
          System.out.println(Integer.toBinaryString(b));
        System.out.println(a&b);
        //agar num & 1==0 ->even digit 
        //agr num & 1==1 -> odd digit 
        //& rule 
        // 0 0 =0
        //0 1=0
        //1 0=0
        //1 1=1

        //xor
        //0 0 0
        //0 1 1
        //1 0 1
        //1 1 0

        //or dono m se koi bhi 1 ho output 1 hoga
        //0 0 0
        //0 1 1
        //1 0 1
        //1 1 1 
    }
}

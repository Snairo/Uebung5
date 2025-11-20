package h2;
public class H2_main{
    public static void main(String[] args){
        int n=678;
        int digits=0;
        int[]a={0,0,0,0,0,0,0,0,0};
        int save;
        int counter=0;
        for(int i=100000000;i>=1;i/=10){
            save=n/i;
            a[counter]=save%10;
            if(save%10>0){
                digits+=1;
            }
            counter+=1;
        }
        for(int i=0; i<a.length; i++) {
            System.out.println("Ziffer "+i+"="+a[i]);
        }
        System.out.println("Digits sind "+digits);
    }
}
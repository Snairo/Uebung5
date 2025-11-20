package h1;
public class H1_main{
    public static void main(String[] args){
        int[]myarray={1,2,3,4,5};
        int save;
        int j=0;
        for(int i=myarray.length-1;i>(myarray.length-1)/2;i--){
            save=myarray[j];
            myarray[j]=myarray[i];
            myarray[i]=save;
            j++;
        }
        System.out.println("Das umgedrehte Array besteht aus den Elementen:");
        for(int i=0; i<myarray.length; i++){
            System.out.println("Index "+i+"="+myarray[i]);
        }
    }
}
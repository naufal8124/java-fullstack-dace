public class reversno {
    public static void main(String[] argS){
    int n=12;
    int sum=0;
    while (n!=0)
         {
            int rem=n%10;
            sum=sum*10+rem;
            n=n/10;

        
    }
    System.out.println(sum);
    
}
}

public class pattern{
    public static void main(String[] args) {
        int n = 5;
        for(int i=1; i<=n; i++){
             for(int s=1; s<=n-i; s++){
                System.out.print(" ");
             }System.out.println(" ");
        }
        System.out.println(i);
        if(i>1){
            for(int m =1; m<=(2*i-1); m++){
                System.out.println();
                for(int i=1; i<=7; i++){
                    System.out.print("4 ");
                }
        }
    }
}
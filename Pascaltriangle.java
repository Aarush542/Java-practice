//      1
//      1 1
//     1 2 1
//    1 3 3 1
//   1 4 6 4 1
public class Pascaltriangle {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int s=4;s>=i;s--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
        System.out.println();
        }
    }
}

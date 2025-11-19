import java.util.scanner;
public class ex3{
     public static void main(String[] args) {
        Scanner Sc =new Scanner(System.in)
            int x; int i;
            do{
                System.out.println("saisir un nombre");
                x=Sc.nextInt();
            }while(x<1 || x>10);
            System.out.println("table de multiplication de "=x);
            for(i=1;i<=10;i++){
                System.out.println(x+"*"+i+"="+(x*i));
            }
        }
     }

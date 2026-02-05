package array;
import java.util.Scanner;
public class PositiviNegativi {
    
    public static void main(String[] args) {
       
        Scanner input= new Scanner(System.in);
        int numeri[]= new int[6];
        int positivo = 0;
        int negativo = 0;
        int zero = 0;
        for(int i=0;i<numeri.length;i++) {
            System.out.print("Inserisci il numero : "+ (i+1));
            numeri[i]=input.nextInt();
            if(numeri[i]>0) {
                positivo ++;
            }else if(numeri[i]< 0) {
                
                negativo++;}
               else {
                zero ++;
                              }
            
            
             
            
        }
        System.out.println("I numeri positivi sono :"+positivo + "\nquelli negativi sono: "+ negativo +", \nmentre gli zeri sono :"+ zero);
        
        
        
    }

}

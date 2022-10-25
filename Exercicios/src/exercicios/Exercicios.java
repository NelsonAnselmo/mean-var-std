
package exercicios;

import java.util.Scanner;



public class Exercicios {


    public static void main(String[] args) {
       
        int num;
        int cont = 0;
        int maiorpar = 0;
        int somaipar = 0;
        float mediainpar=0;

        Scanner ent = new Scanner(System.in);

        do {

            System.err.println("Digite o valor que deseja: ");
            num = ent.nextInt();

            if (num % 2 == 0) {

                if (num > maiorpar) {

                    maiorpar = num;

                }
            } else {

                somaipar = somaipar + num;
                cont = cont + 1;
            }

        } while (num!= 0);
        
        mediainpar = somaipar/cont;
        System.out.println("Maior numero para e: "+maiorpar);
        System.out.println("A media dos imares e: "+mediainpar);
    }
    
}

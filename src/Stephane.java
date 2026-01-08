import java.util.*;
public class Stephane {
    public static void main (String[] args){
        Scanner clavier= new Scanner(System.in);
        int  a, b, c;
        System.out.println("svp entrer le nombre");
       a = clavier.nextInt();
        System.out.println("svp entrer le nombre");
        b = clavier.nextInt();
        System.out.println("svp entrer le nombre");
        c = clavier.nextInt();


        if (a>b && b>c) {
            System.out.println("a est le plus grand nombre");



        }
        int[] tab = {32, 15, 48, 21, 9, 42, 17};
        triParSelection(tab);
        System.out.println(Arrays.toString(tab));
        int[] tab2 = {33, 12, 499, 29, 91, 42, 17};
        triParInsertion(tab2);
        System.out.println(Arrays.toString(tab2));


        String S1 = "Hamza";
        String S2 = "Hllod";

        System.out.println(S1.compareTo(S2));

    }
    public static void triParSelection(int[] tab) {
        int ppe, ippe, echange;
        for (int i = 0; i < tab.length -1; i++) {
            ppe = tab[i];
            ippe = i;
            for (int j = i + 1; j < tab.length; j++) {
                if (tab[j]<ppe){
                    ppe = tab[j];
                    ippe = j;
                }
            }

            echange = tab[i];
            tab[i] = ppe;
            tab[ippe] = echange;

        }

    }

    public static void triParInsertion(int[] tab) {
        for (int i = 1; i < tab.length; i++) {
            int element = tab[i];
            int j;
            for (j = i - 1; j >= 0 && tab[j] > element; j--) {
                tab[j + 1] = tab[j];
            }
            tab[j + 1] = element;
    }    }
}



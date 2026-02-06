public class fonctions {
    public static void main (String[] args){

        System.out.println(calculerfactorille(5));



    }
    /*Écrivez une fonc-on appelée calculerFactorielle qui prend un en-er posi-f n en
paramètre et renvoie la factorielle de n en tant que int.*/
    public static  int calculerfactorille (int n){
        int resultat = 1;
        for (int i = 1; i <=n; i++) {
            resultat= resultat*i;


        }
        return resultat;


    }
}

    /*Écrivez une fonc-on appelée fibonacci qui prend un en-er n en paramètre et renvoie le
n-ème nombre de Fibonacci en tant que int.*/

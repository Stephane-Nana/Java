import java.util.*;
public class verification {
    public static void main(String[] args) {

        List<String> listDeTaches = new ArrayList<>();
        Scanner clavier = new Scanner(System.in);


        while (true) {
            System.out.println("Menu :");
            System.out.println("1.	Ajouter une tÃ¢che ");
            System.out.println("2.	Afficher toutes les tÃ¢ches");
            System.out.println("3.	Supprimer une tÃ¢che");
            System.out.println("4.	Quitter le programme");

            try {

                int option = clavier.nextInt();
                clavier = new Scanner(System.in);


                if (option == 1) {
                    System.out.println("Saisissez la tache a ajouter ");
                    listDeTaches.add(clavier.nextLine());
                } else if (option == 2) {
                    System.out.println(listDeTaches);
                } else if (option == 3) {
                    System.out.println("Saisissez l'index de la tache a supprimer ");
                    clavier = new Scanner(System.in);
                    int index = clavier.nextInt();
                    while (index >= listDeTaches.size()) {
                        System.out.println("le nombre d'element doit etre inferieure a " + listDeTaches.size());
                        clavier = new Scanner(System.in);
                        index = clavier.nextInt();
                    }
                    listDeTaches.remove(index);

                } else if (option == 4) {
                    break;
                } else {
                    System.out.println("Veuillez saisir un nombre entre 1 et 4 en vous basant sur les options");
                }

            } catch (InputMismatchException e) {
                System.out.println("Veuillez saisir un nombre entre 1 et 4 en vous basant sur les options");
            }

            clavier = new Scanner(System.in);
        }
    }
}
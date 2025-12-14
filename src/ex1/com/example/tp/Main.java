package ex1.com.example.tp;


import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        ShoppingList list = new ShoppingList();
        Scanner sc = new Scanner(System.in);

        list.add(new Item("hello",3));
        list.add(new Item("hello",2));
        list.add(new Item("hello",4));
        list.add(new Item("hello",2));

        list.displayListItems();
        list.sortListIeItem();
        list.displayListItems();

        System.out.println("Gestion de la liste de courses");

        while (true) {
            System.out.println("\nCommandes : add, remove, find, show, sort, exit");
            System.out.print("Entrez une commande : ");

            String cmd = sc.nextLine().trim().toLowerCase();
            switch (cmd) {
                case "add":
                    handleAdd(list,sc);
                    break;
                case "remove":
                    System.out.print("Article à supprimer : ");
                    list.remove(sc.nextLine().trim());
                    break;
                case "find":
                    System.out.print("Article à rechercher : ");
                    list.contains(sc.nextLine().trim());
                    break;
                case "show":

                    if ((list.get(1) instanceof Item)) {
                        list.display();
                    } else {
                        list.displayListItems();
                    }
                    break;
                case "sort":
                    list.display();
                    list.sort();
                    list.display();
                    break;
                case "exit":
                    System.out.println("Au revoir !");
                    sc.close();
                    return;
                default:
                    System.out.println("Commande inconnue.");
            }
        }
    }

    public static void handleAdd(ShoppingList shoppingList,Scanner scanner){
        while (true) {
            System.out.println("\n=== AJOUTER UN ARTICLE ===");
            System.out.println("1. Article simple (juste le nom)");
            System.out.println("2. Article détaillé Item(nom, quantité)");
            System.out.println("3. Retour au menu principal");
            System.out.print("Choix (1-3) : ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Nom de l'article : ");
                    String name = scanner.nextLine().trim();
                    if (!name.isEmpty()) {
                        shoppingList.add(name);  // adds String
                        System.out.println("→ Ajouté comme article simple.");
                    } else {
                        System.out.println("Nom vide, annulé.");
                    }
                }
                case "2" -> {
                    System.out.print("Nom : ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Nom vide, annulé.");
                        continue;
                    }


                    System.out.print("Quantité (nombre) : ");
                    String qtyInput = scanner.nextLine().trim();
                    int quantity = 1;
                    try {
                        quantity = Integer.parseInt(qtyInput);
                        if (quantity < 1) quantity = 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Quantité invalide → mise à 1 par défaut.");
                    }

                    shoppingList.add(new Item(name, quantity));
                    System.out.printf("→ '%s' quantity %d ajouté ", name, quantity);
                }
                case "3" -> {
                    return; // exit the add menu
                }
                default -> System.out.println("Choix invalide, veuillez entrer 1, 2 ou 3.");
            }
        }
    }
}

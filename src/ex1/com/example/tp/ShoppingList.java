package ex1.com.example.tp;

import java.util.*;

public class ShoppingList {
    private List<String> items = new ArrayList<>();
    private List<Item> listofitems = new ArrayList<>();

    public void add(String item) {
        items.add(item);
        System.out.println("'" + item + "' ajouté.");
    }

    public void add(Item item) {
        listofitems.add(item);
        System.out.println("'" + item + "' ajouté.");
    }






    public boolean remove(String item) {
        boolean ok = items.remove(item);
        if (ok) {
            System.out.println("'" + item + "' supprimé.");
        } else {
            System.out.println("'" + item + "' introuvable.");
        }
        return ok;
    }



    public boolean contains(String item) {
        boolean present = items.contains(item);
        if (present) {
            System.out.println("'" + item + "' est dans la liste.");
        } else {
            System.out.println("'" + item + "' n'est pas dans la liste.");
        }
        return present;
    }

    public void display() {
        System.out.println("\nVotre liste de courses :");
        if (items.isEmpty() ) {
            System.out.println("(vide)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, items.get(i));
            }
        }
    }

    public void displayListItems() {
        System.out.println("\nVotre liste de courses :");
        if (listofitems.isEmpty()) {
            System.out.println("(vide)");
        } else {
            for (int i = 0; i < listofitems.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, listofitems.get(i));
            }
        }
    }

    public void sort() {

        Collections.sort(items);
    }

    public void sortListIeItem() {
        listofitems.sort(Comparator.comparing(Item -> Item.getQuantite()));
    }


    public Object get(int i) {
        return i;
    }
}

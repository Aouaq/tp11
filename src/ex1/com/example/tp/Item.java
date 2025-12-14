package ex1.com.example.tp;

public class Item {
    protected String nom;
    protected int quantite;

    public Item(String nom, int quantite) {
        this.nom = nom;
        this.quantite = quantite;
    }

    public String getNom() {
        return nom;
    }

    public int getQuantite() {
        return quantite;
    }

    @Override
    public String toString() {
        return "Item{" +
                "nom='" + nom + '\'' +
                ", quantite=" + quantite +
                '}';
    }
}

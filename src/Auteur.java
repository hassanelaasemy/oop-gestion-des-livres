public class Auteur extends Personne{
    private int numAuteur;

    public Auteur(int numAuteur, String nom, String prenom, String email, String tel) {
        super(nom, prenom, email, tel);
        this.numAuteur = numAuteur;
    }

    @Override
    public String toString() {
        return super.toString() + "Adherent{" + "numAuteur=" + numAuteur + '}';
    }
}

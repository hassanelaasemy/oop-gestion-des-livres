public class Adherent extends Personne {
    private int numAdherent;
    public Adherent(String nom, String prenom, String email, String tel, int numAdherent) {
        super(nom, prenom, email, tel);
        this.numAdherent = numAdherent;
    }
    @Override
    public String toString() {
        return super.toString() + "Adherent{" + "numAdherent=" + numAdherent + '}';
    }
}

public class Equipe {

    private int id;
    private String nom;
    private String couleur;
    private int matchsGagnes;
    private String niveauElimination;
    private boolean enCompetition;

    public Equipe(int id, String nom, String couleur) {
        this.id = id;
        this.nom = nom;
        this.couleur = couleur;
        this.matchsGagnes = 0;
        this.enCompetition = true;
        this.niveauElimination = "";
    }

    public void gagnerMatch() {
        matchsGagnes++;
    }

    public void eliminer(String niveau) {
        enCompetition = false;
        niveauElimination = niveau;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getMatchsGagnes() { return matchsGagnes; }
    public boolean isEnCompetition() { return enCompetition; }
    public String getNiveauElimination() { return niveauElimination; }

    @Override
    public String toString() {
        return nom + " (" + couleur + ") - Victoires : " + matchsGagnes;
    }
}
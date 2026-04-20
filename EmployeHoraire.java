import java.time.LocalDate;

public class EmployeHoraire extends Employe {
    private double tauxHoraire;
    private double heuresTravaillees;

    public EmployeHoraire(int id, String nom, String email, String departement, LocalDate dateEmbauche,
                          double tauxHoraire, double heuresTravaillees) throws InvalidWorkDataException {
        super(id, nom, email, departement, dateEmbauche);
        if (heuresTravaillees > 240) {
            throw new InvalidWorkDataException("Trop d'heures");
        }
        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    @Override
    public double calculerSalaireBrut() {
        if (heuresTravaillees <= 180) {
            return heuresTravaillees * tauxHoraire;
        }
        return (180 * tauxHoraire) + ((heuresTravaillees - 180) * tauxHoraire * 1.25);
    }

    public double getTauxHoraire() { return tauxHoraire; }
    public double getHeuresTravaillees() { return heuresTravaillees; }
}
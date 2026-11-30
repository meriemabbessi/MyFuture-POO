public class Main {
    public static void main(String[] args) {
        CampagnePub c1=new CampagnePub("C101", "orange", 120.0, "Social");
        CampagnePub c2=new CampagnePub("C102", "Ooredoo");
        c1.getterId();
        c1.getterNomClient();
        c1.getterBudgetBase();
        c1.getterTypeMedia();
        c1.getterEstActive();
        c1.setterId("C11");
        c1.setterNomClient("orange");
        c1.setterBudgetBase(200.0);
        c1.setterTypeMedia("Display");
        c1.setterEstActive(false);
        c1.calculerCoutTotal();
        c2.calculerCoutTotal();
        c1.afficher();
        c2.afficher();
        System.out.println("class Marketing");
        AgenceMarketing a1=new AgenceMarketing("orange", 7);
        a1.ajouterCampagne(c1);
        a1.ajouterCampagne(c2);
        a1.rechercherPremiereInactive();
        a1.compterCampagnesJusquauPlafond(120.0);
        a1.afficherToutesLesCampagnes();
    }}

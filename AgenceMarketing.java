public class AgenceMarketing {
    //attributs
    private String nomAgence;
    private CampagnePub[] catalogue;
    private int nbCampagne;
    //constructeur
    public AgenceMarketing(String nomAgence,int capaciteMax){
        catalogue=new CampagnePub[capaciteMax];
        nbCampagne=0;
    }
    public boolean ajouterCampagne(CampagnePub c){
        if(nbCampagne<catalogue.length){
            catalogue[nbCampagne]=c;
            nbCampagne=nbCampagne+1;
            return true;
        }
        else{
            return false;
        }
    }
    public CampagnePub rechercherPremiereInactive(){
        int i=0;
        while(i<nbCampagne){
            if(catalogue[i].estActive==false){
                return catalogue[i];
            }
        i=i+1;
        }
        return null;

    }
    public int compterCampagnesJusquauPlafond (double plafondRotal){
        double s=0;
        int a=0;
        int i=0;
        if(nbCampagne==0){
            return 0;
        }
        do{
            double cout=catalogue[i].calculerCoutTotal();
            if(cout+s<=plafondRotal){
                s=s+cout;
                a=a+1;
            }
            else{
                break;
            }
            i=i+1;

        }
        while(i<nbCampagne && s<=plafondRotal);
        return a;

    }
    public void afficherToutesLesCampagnes(){
        for(int i=0 ;i<=nbCampagne;i++){
            catalogue[i].afficher();
        }
    }
}

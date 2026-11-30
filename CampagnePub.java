import java.util.Scanner;

public class CampagnePub {
    //attributs
    String id;
    String nomClient;
    double budgetBase;
    String typeMedia;
    boolean estActive;
    //getters
    public String getterId(){
        return id;
    }
    public String getterNomClient(){
        return nomClient;
    }
    public double getterBudgetBase(){
        return budgetBase;
    }
    public String getterTypeMedia(){
        return typeMedia;
    }
    public boolean getterEstActive(){
        return estActive;
    }
    //setters
    public void setterId(String a){
        id=a;
    }
    public void setterNomClient(String b){
        nomClient=b;
    }
    public void setterBudgetBase(double c){
        if(c>0){
            budgetBase=c;
        }
        else{
            System.out.println("erreur v");
            budgetBase=100.0;
        }
    }
    public void setterTypeMedia(String d){
        typeMedia=d;
    }
    public void setterEstActive(boolean e){
        estActive=e;
    }
    //constructeur1
    public CampagnePub (String a,String b,double c,String d){
        id=a;
        nomClient=b;
        setterBudgetBase(c);
        typeMedia=d;
        estActive=true;
    }
    //constructeur 2
    public CampagnePub(String a,String b){
        this(a,b,200.0,"Social");


    }
    public double calculerCoutTotal(){
        double coutTotal=0.0;


    
            switch(typeMedia){
                case "Social":
                    coutTotal=budgetBase*1.15;
                    break;
                case "Search":
                    coutTotal=budgetBase*1.20;
                    break;
                case "Display":
                    coutTotal=budgetBase*1.10;
                    break;
                default :
                    coutTotal=budgetBase*1.05;
                    break;
        

            


        }
        

        return coutTotal;
    }

    
    
    public void afficher(){
        System.out.println(id+"  "+nomClient+"  "+typeMedia+"  "+budgetBase+"   cout total:"+calculerCoutTotal());

    }






}


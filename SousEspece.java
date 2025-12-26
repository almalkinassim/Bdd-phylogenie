import java.util.*;
public class SousEspece extends Espece {
    private String nomEmbr;
    private String nomC;
    private String nomO;
    private String nomFam;
    private String nomG;
    private String nomE;
    private String nomSE;

    public SousEspece(String embr, String clss,String ordr, String FamS, String gnr, String esp, String sousEsp){
        super(embr,clss,ordr,FamS,gnr,esp);
        this.nomEmbr= embr;
        this.nomC = clss;
        this.nomO = ordr;
        this.nomFam = FamS;
        this.nomG = gnr;
    	this.nomE = esp; 
        this.nomSE = sousEsp;
    }
    public SousEspece(String embr, String clss,String ordr, String FamS, String gnr, String esp){
        super(embr,clss,ordr,FamS,gnr,esp);
        this.nomEmbr= embr;
        this.nomC = clss;
        this.nomO = ordr;
        this.nomFam = FamS;
        this.nomG = gnr;
    	this.nomE = esp;
    }
    
    @Override 
    public String toString() {
        if (nomSE == null)
    	    return nomEmbr + " | " + nomC + " | " + nomO + " | " + nomFam + " | " + nomG + " | " + nomE;
        else{
            return nomEmbr + " | " + nomC + " | " + nomO + " | " + nomFam + " | " + nomG + " | " + nomE + " | "+ nomSE;
        }
    } 
    
}

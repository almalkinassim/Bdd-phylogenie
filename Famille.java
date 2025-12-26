import java.util.*;

public class Famille extends Ordre{
    private String nomF;
 
 //constructeur:   
    public Famille(String embr, String clss,String ordr, String FamS){
    	super(embr,clss,ordr);
        this.nomF = FamS; 
    }
    
}


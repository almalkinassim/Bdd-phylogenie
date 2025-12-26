import java.util.*;

public class Espece extends Genre{
    private String nomE;
 
 //constructeur:   
    public Espece(String embr, String clss,String ordr, String FamS, String gnr, String esp){
        super(embr,clss,ordr,FamS,gnr);
    	this.nomE = esp; 
    }
    
    
}


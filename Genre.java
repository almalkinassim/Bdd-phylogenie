import java.util.*;

public class Genre extends Famille{
    private String nomG;

 
 //constructeur:   
    public Genre(String embr, String clss,String ordr, String FamS, String gnr){
    	super(embr,clss,ordr,FamS);
        this.nomG = gnr; //
    }
    
    
}


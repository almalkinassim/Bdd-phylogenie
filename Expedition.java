import java.util.*; 
import java.time.*;

public class Expedition{
	public String IDexp;
	public String nomexp;
	public String zoolgs;
	public LocalDate dDebut;// On utulise LocalDate car on peut lui enlever l'heure
	public LocalDate dFin;
	public String regions;
	public String animx;

	//constructeurs
	public Expedition(){}

	public Expedition(String ID){
		this.IDexp = ID;

	}

	public Expedition(String ID, String nom, LocalDate debut, LocalDate fin, String regions) {
		this.IDexp = ID;
		this.nomexp = nom;
		this.dDebut = debut;
		this.dFin = fin;
		this.regions = regions;
	}

	public Expedition(String ID, String nom, LocalDate debut, LocalDate fin, String regions, String animx) {
		this.IDexp = ID;
		this.nomexp = nom;
		this.dDebut = debut;
		this.dFin = fin;
		this.regions = regions;
		this.animx = animx;
	}
	public Expedition(String ID, String nom, String zoolgs, LocalDate debut, LocalDate fin, String regions, String animx) {
		this.IDexp = ID;
		this.nomexp = nom;
		this.zoolgs = zoolgs;
		this.dDebut = debut;
		this.dFin = fin;
		this.regions = regions;
		this.animx = animx;
	}

	public Expedition(String ID, String nom, String zoolgs, LocalDate debut, LocalDate fin, String regions) {
		this.IDexp = ID;
		this.nomexp = nom;
		this.zoolgs = zoolgs;
		this.dDebut = debut;
		this.dFin = fin;
		this.regions = regions;
	}
	@Override
	public String toString() {
		if(zoolgs== null && animx == null){
			return "IDExp: " +IDexp + " | " + "nomexp:" + nomexp  + " | " + "date de debut: "+ dDebut + " | " + "date de fin : "+ dFin + " | " + "regions explorees: "+ regions ;
		}
		if(zoolgs== null){
			return "IDExp: " + IDexp + " | " + "nomexp: " + nomexp + " | " + "date de debut: "+ dDebut + " | " + "date de fin: " + dFin + " | " +  "regions explorees:"+ regions + " | " + animx ;
		}
		if(animx== null){
			return "IDExp: " + IDexp + " | " + "nomexp: " + nomexp + " | " + zoolgs + " | " + "date de debut: "+ dDebut + " | " + "date de fin: " + dFin + " | " +  "regions explorees: "+ regions;
		}
			return "IDExp: " + IDexp + " | " + "nomexp: " + nomexp + " | " + zoolgs + " | " + "date de debut: "+ dDebut + " | " + "date de fin: " + dFin + " | " +  "regions explorees : "+ regions + " | " + animx ;
		
	}

}



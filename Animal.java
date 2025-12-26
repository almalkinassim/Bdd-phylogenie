import java.util.*;

public class Animal {
	private String nomCommun;
	private String taxonomie;
	private String regions;
	private String regimeAlimentaire;
	private String statutConservation;
	private String expeditions;
	private String zoolgs;

	//Constructeur
	
	public Animal(String nomCommun, String taxonomie, String regions, String regimeAlimentaire, String statutConservation, String expeditions, String zoo){
		this.nomCommun = nomCommun;
    	this.taxonomie = taxonomie;
    	this.regions = regions;
    	this.regimeAlimentaire = regimeAlimentaire;
    	this.statutConservation = statutConservation;
    	this.expeditions = expeditions;
		this.zoolgs = zoo;
	}
	
	public Animal(String nomCommun, String taxonomie, String regions, String regimeAlimentaire, String statutConservation, String expeditions) {
    	this.nomCommun = nomCommun;
    	this.taxonomie = taxonomie;
    	this.regions = regions;
    	this.regimeAlimentaire = regimeAlimentaire;
    	this.statutConservation = statutConservation;
    	this.expeditions = expeditions;
	}
	
		public Animal(String nomCommun, String regions, String regimeAlimentaire, String statutConservation, String expeditions) {
    	this.nomCommun = nomCommun;
    	this.regions = regions;
    	this.regimeAlimentaire = regimeAlimentaire;
    	this.statutConservation = statutConservation;
    	this.expeditions = expeditions;
	}

	public Animal(String nomCommun, String regions, String regimeAlimentaire, String statutConservation) {
    	this.nomCommun = nomCommun;
    	this.regions = regions;
    	this.regimeAlimentaire = regimeAlimentaire;
    	this.statutConservation = statutConservation;
	}
	

		@Override
		public String toString(){
			if(expeditions == null){
				return "Nom Animal: "+nomCommun + " | "+ "Taxonomie: "+taxonomie + " | " + "region animal: "+regions + " | " + "regime alimentaie: "+ regimeAlimentaire + " | " + "statut de conservation: "+ statutConservation + " | " + zoolgs;
			}
			if(zoolgs == null){
				return "Nom Animal: " + nomCommun + " | "+ "Taxonomie: "+ taxonomie + " | " + "region animal: " + regions + " | " + "regime alimentaie: "+ regimeAlimentaire + " | " + "statut de conservation: "+ statutConservation + " | " + expeditions;
			}
			if(expeditions == null && zoolgs == null){
				return "Nom Animal: "+nomCommun + " | "+ "Taxonomie: "+taxonomie + " | " + "region animal: "+regions + " | " + "regime alimentaie: "+ regimeAlimentaire + " | " + "statut de conservation: "+ statutConservation;
			}
			return "Nom Animal: " + nomCommun + " | "+ "Taxonomie: "+ taxonomie + " | " + "region animal: " + regions + " | " + "regime alimentaie: "+ regimeAlimentaire + " | " + "statut de conservation: "+ statutConservation + " | " + expeditions + " | " + zoolgs;

		}
	
}

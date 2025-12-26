import java.util.*;

public class Zoologiste {
	private String idZoo;
	private String nomZoo;
	private String expdZoo;

	//Constructeur
	public Zoologiste(String idZoo, String nomZoo) {
		this.idZoo = idZoo;
		this.nomZoo = nomZoo;
	}

	public Zoologiste(String idZoo, String nomZoo, String expdZoo) {
		this.idZoo = idZoo;
		this.nomZoo = nomZoo;
		this.expdZoo = expdZoo;
	}

	@Override
	public String toString() {
		if(expdZoo == null) {
			return "IDZoo: " + idZoo + " | " + "NomZoo: " + nomZoo;
		}
		else {
			return "IDZoo: " + idZoo + " | " + "NomZoo: "+nomZoo + " | " +expdZoo;
		}
	}

}


import java.util.*;
import java.io.*;// la bibliotheque .io contient les focntions come File ou FileWriter pour creer des fichiers qui nous servirons comme "Base de donnees" ou on stockera les informations a  retenir comme espece, expedition etc...
import java.time.*;// time nous permet d'accerder a format qui va nous convertir les string en Date
import java.time.format.*;

public class Main {

	public static void main(String args[]) {

		Scanner scan = new Scanner(System.in);
		String txtMenu = "Projet de POO: Registre Phylogenetique \n \t Nassim AL MALKI - 20230500 \n \t Emma GAIRAUD HESS - 20233452 \n |==========================================|\n"
			+  " |\t0: Eteindre le programme \t    |\n"
			+  " |\t1: Consulter les especes et animaux |\n" + " | \t2: Consulter expeditions\t    |\n"
			+  " | \t3: Consulter zoologiste  \t    |\n | " + " \t4: Modifier espece et animaux \t    |\n"
			+  " | \t5: Modifier expedition \t\t    |\n" + " | \t6: Modifier zoologiste \t            |\n"
			+  " | \t7: Indice d'abreviations \t    |\n" + " |==========================================| \n";

		System.out.println(txtMenu);
		System.out.println("Selectionez une option en tappant le numéro correspondant:");
		int choix = scan.nextInt();
		scan.nextLine();
		boolean Ismenureal = true;
		while(Ismenureal == true){
			if(choix > 7 || choix < 0){
				System.out.println(txtMenu);
				System.out.println("Selectionez une option en tappant le numéro correspondant:");
				choix = scan.nextInt();
				continue;
			}
			switch (choix) {
				case 0:
					System.out.println("Voulez vous éteindre l'application? (0 pour OUI et 1 pour NON)");
					int eteindre = scan.nextInt();
					if(eteindre == 0){
						Ismenureal = Menu.Eteindre();
						break;
						}
					if(eteindre == 1){
						System.out.println(txtMenu);
						System.out.println("Selectionez une option en tappant le numéro correspondant:");
						choix = scan.nextInt();
						break;
					}
					if(eteindre !=0 || eteindre !=1){
						break;
					}
				
					
					break;
				case 1:
					System.out.print(" \t 0: Retourner au menu principal \n \t 1: Voir toutes les especes (->generer arbre phylogenique) \n \t 2: Voir toutes les animaux (nom commun) \n ");
					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix1 = scan.nextInt();
					if(choix1 > 2 || choix1 < 0){
						break;
						}
					switch (choix1) {
						
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
						 	break;

						case 1:
							Menu.triTaxonomie("BDDespece.txt");
							System.out.print("\n");
							break;

						case 2:
							Menu.VoirBDD("BDDanimal.txt");
							System.out.print("\n");
							break;
					}
					break;

				case 2:
					System.out.print("\t 0: Retourner au menu principal \n\t 1: Voir toutes les expeditions \n");
					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix2 = scan.nextInt();
					scan.nextLine();
					if(choix2 > 1 || choix2 < 0){
						break;	
						}
					switch (choix2) {
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
							
						 	break;
						case 1:
							Menu.VoirBDD("BDDexpedition.txt");
							System.out.print("\n");
							break;
					}
					break;

				case 3:
					System.out.print("\t 0: Retourner au menu principal \n\t 1: Voir tous les zoologistes \n");

					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix3 = scan.nextInt();
					scan.nextLine();
					if(choix3 > 1 || choix3 < 0){
						break;
						}
					switch (choix3) {
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
							break;
						case 1:
							Menu.VoirBDD("BDDZoo.txt");
							break;
					}
					break;

				case 4:

					System.out.println("\t 0: Retourner au menu principal \n \t 1: Ajouter espèce \n \t 2: Ajouter animal \n \t 3: Supprimer une espèce \n \t 4: Supprimer un animal ");
					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix4 = scan.nextInt();
					scan.nextLine();
					if(choix4 > 4 || choix4 < 0){
						break;
						}
				
					switch (choix4) {
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
						 	break;

						case 1:
							Menu.AddEspece("BDDespece.txt");
							System.out.print("\n");
							break;
						case 2:
							Menu.AddAnimal("BDDanimal.txt");
							System.out.print("\n");
							break;

						case 3:
							Menu.VoirBDD("BDDespece.txt");
							Menu.supprBDD("BDDespece.txt");
							System.out.print("\n");
							break;

						case 4:
							Menu.VoirBDD("BDDanimal.txt");
							Menu.supprBDD("BDDanimal.txt");
							System.out.print("\n");
							break;
					}
					break;
				
				case 5:

					System.out.println("\t 0: Retourner au menu principal \n \t 1: Ajouter une expédition \n \t 2: Supprimer une expedition");

					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix5 = scan.nextInt();
					scan.nextLine();
					if(choix5 > 2 || choix5 < 0){
						break;
						}
					switch (choix5) {
						case 0:
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
						 	break;
						
						case 1:
							Menu.AddExpedition("BDDexpedition.txt");
							System.out.print("\n");
							break;

						case 2:
							Menu.VoirBDD("BDDexpedition.txt");
							Menu.supprBDD("BDDexpedition.txt");
							System.out.print("\n");
							break;
					}
					break;
				case 6:

					System.out.println("\t 0: Retourner au menu principal \n\t 1: Ajouter un zoologiste \n \t 2: Supprimer un zoologiste");

					System.out.println("Selectionez une option en tappant le numéro correspondant:");
					int choix6 = scan.nextInt();
					scan.nextLine();
					if(choix6 > 2 || choix6 < 0){
						break;
						}
					switch (choix6) {
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
							scan.nextLine();
						 	break;
						case 1:
							Menu.AddZoo("BDDZoo.txt");
							System.out.print("\n");
							break;

						case 2:
							Menu.VoirBDD("BDDZoo.txt");
							Menu.supprBDD("BDDZoo.txt");
							System.out.print("\n");
							break;
					}

					break;
				
				case 7:

					System.out.println("\t 0: Retourner au menu principal \n \t 1: Regions \n \t 2: Statut de conservation");

					System.out.println("Selectionez une option en tappant le numero correspondant:");
					int choix7 = scan.nextInt();
					scan.nextLine();
					if(choix7 > 2 || choix7 < 0){
						break;
						}
					switch (choix7) {
						case 0 :
							System.out.println(txtMenu);
							System.out.println("Selectionez une option en tappant le numéro correspondant:");
							choix = scan.nextInt();
						 	break;
						case 1:
						System.out.println(
								"Regions: \n \n \t AFRIQUE \n AFN | Afrique du Nord \n AFW | Afrique de l'Ouest \n AFS | Afriquee du Sud \n AFE | Afrique de l'Est \n AFC | Afrique Centrale \n \n \t AMERIQUE \n AMN | Amérique du Nord \n AMC | Amérique Centrale \n AMS | Amérique du Sud \n CRB | Caraïbes \n \n \t ASIE \n ASW | Asie de l'Ouest \n SAS | Asie du Sud \n ASE | Asie de l'Est \n SEA | Asie du Sud-Ouest \n \n \t EUROPE \n EUN | Europe du Nord \n EUW | Europe de l'Ouest (Europe Centrale) \n EUS | Europe du Sud \n EUE | Europe de l'Est \n \n \t OCEANIE \n NZA | Australie et Nouvelle-Zélande \n MLN | Mélanésie \n PLN | Polynésie \n MCN | Micronésie \n \n \t ANTARCTIQUE \n ANT | Antarctique \n \n ");
						
							break;
						case 2:
							System.out.println(
									"Statut de conservation: \n \n EX | Eteint \n EW | Eteint à l'état sauvage \n \n CR | En danger critique \n EN | En danger \n VU | Vulnerable \n NT | Quasi-menace \n LC | Préoccupation mineure \n \n DD | Données insuffisantes \n NE | Non-evalué \n");
							break;
					}
					break;
			}
		}
	}
}

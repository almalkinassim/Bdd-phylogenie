import java.util.*;
import java.io.*;
import java.time.*;// time nous contien format qui nous permettra de convertir nos String en Date
import java.time.format.*;
import java.nio.file.*;// la libraire new input output contient la fonction Files et path qui vont nous permettre de compter le nombre de lignes de maniere plus efffciace

public class Menu {

	public static String IDUnique(String BDDid, String IDStr, String motif){// Dans cet methode on va lire les BDD pour savoir si l'ID existe ou non dans le BDD
		//----------------------------------------Lecture du fichier---------------------------------------------
		File BDDexist = new File(BDDid);
		Scanner scan = new Scanner(System.in);

		while(BDDexist.exists()){
			if(BDDexist.exists() == false){
				System.out.println("Ce document n'existe pas");
				break;
			}

			if(BDDexist.exists() == true){
			 // lecture du fichier
				
				if(motif.contains("cette sous espèce")){
					System.out.println("Veuillez entrer une valeur pour " + motif + " (Appuyez 0 pour sauter cette étape)");
					IDStr = scan.nextLine();
					if(IDStr.equals("0")){
						break;
					}
					else{
						try (BufferedReader reader = new BufferedReader(new FileReader(BDDid))) {
						
						String ligne;
						// copier la ligne en exp
						while ((ligne = reader.readLine()) != null) {
							while (ligne.contains(IDStr)) {  
								System.out.println(motif + " est déjà utilisée. Veuillez entrer une nouvelle valeur pour " + motif);
								IDStr = scan.nextLine();
						}
						}
						} 	catch (IOException e) {
							e.printStackTrace();
							}
					}
					break;
					
				}
				if(!motif.equals("cet sous espèce")){
					System.out.println("Veuillez entrer une valeur pour " + motif);
					IDStr = scan.nextLine();
				
		
					try (BufferedReader reader = new BufferedReader(new FileReader(BDDid))) {
	
						String ligne;
					// copier la ligne en exp
						while ((ligne = reader.readLine()) != null) {
							while (ligne.contains(IDStr)) {  
								System.out.println(motif + "est déjà utilisée. Veuillez entrer une nouvelle valeur pour " + motif);
								IDStr = scan.nextLine();
								
							}
						}
						} 	catch (IOException e) {
						e.printStackTrace();
						}
						break;
				}
			 
				
				}
			break;
			
		 } 
		return IDStr;

	}

	public static void AddEspece(String File) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Définissez votre embranchement");
		String embrS = scan.nextLine();

		System.out.println("Définissez votre classe");
		String clasS = scan.nextLine();

		System.out.println("Définissez votre ordre");
		String ordrS = scan.nextLine();

		System.out.println("Définissez votre famille");
		String famS = scan.nextLine();

		System.out.println("Définissez votre genre");
		String genrS = scan.nextLine();

		
		String espS = null;

		String Ssesp = null;
		Ssesp = IDUnique(File, Ssesp, "cette sous espèce");

		if(Ssesp.equals("0")){// Si l espece n 'a pas de sous espece'
			espS = IDUnique(File, espS, "cette espèce");
			SousEspece esp = new SousEspece(embrS, clasS, ordrS, famS, genrS, espS);
			System.out.println("L'espèce est: "+ esp);
			
				try {
			FileWriter writer = new FileWriter(File, true);// File Writer a deux arguments, la defintion du doc et le boolean qui determine si on peut ajouter des infos
			writer.write(esp + "\n");
			writer.close();
			System.out.println("Votre espèce a ete sauvegardée");
			}
				catch (Exception e) {// catch permet d'ignorer certains types de problemes et fait que le programme marche apres tout
			System.out.println("Error!");
			}
		}
		else{
		System.out.println("Définissez votre espèce");
		espS = scan.nextLine();
			
		SousEspece Sousesp = new SousEspece(embrS,clasS,ordrS,famS,genrS,espS,Ssesp);
		System.out.println("L'espèce est: "+ Sousesp);
		
		try {
			FileWriter writer = new FileWriter(File, true);// File Writer a deux arguments, la defintion du doc et le boolean qui determine si on peut ajouter des infos
			writer.write(Sousesp + "\n");
			writer.close();
			System.out.println("Votre espèce a ete sauvegardée");

		}
		catch (Exception e) {// catch permet d'ignorer certains types de problemes et fait que le programme marche apres tout
			System.out.println("Error!");
		}
		}
	}

	public static void VoirBDD(String Fichier) {

		try(FileReader inputFile = new FileReader(Fichier)) {
			BufferedReader bufferReader = new BufferedReader(inputFile);// on prend buffered reader car il a la propriete de lire u fichier
			Path path = Paths.get(Fichier);
			long nbrlignes = Files.lines(path).count();
			String line;
			while ((line = bufferReader.readLine()) != null) {
				System.out.println(line);
			}
			if(nbrlignes == 0){
				System.out.println("Document vide");
			}
			bufferReader.close();
		} catch (FileNotFoundException e) {
			System.out.println("File not found: " + e.getMessage());
		} catch (IOException e) {
			System.out.println("An error occurred while reading the file: " + e.getMessage());
		}
	}

	public static void supprBDD(String nomFichier) {

		Scanner scan = new Scanner(System.in);
		List<String> Listlignes = new ArrayList<>();// pour supprimer une ligne il faut reecrire tout le document dans cette liste on stockera temporairement les informations du document

	//-------------------------------------------------- LECTURE ----------------------------------------------
		try (BufferedReader reader = new BufferedReader(new FileReader(nomFichier))) {
			String ligne;
			boolean supprValide = true;
			while(supprValide){
				while ((ligne = reader.readLine())  != null) {
					Listlignes.add(ligne);
				}
				if(Listlignes.size() == 0){
					System.out.println("Document vide");	
					supprValide = false;
					break;
				}
	//------------------------------------------------- SUPPRIMER ------------------------------------------
				System.out.println("Donnez la ligne que vous souhaitez supprimer");
				int lignesSupr = scan.nextInt() -1 ;

				if (lignesSupr >= 0 && lignesSupr < Listlignes.size()) {
					Listlignes.remove(lignesSupr);
					System.out.println("ligne supprimée");
					supprValide = false;
					break;
					} 	
				if(lignesSupr == -1){
					break;
					}
		
				else {
					System.out.println("Veuillez entrer une ligne valide");// au cas ou on entre une ligne qui n'est pas rempli
					}
				}

		} catch (IOException e) {
			e.printStackTrace();
		}

		
	

		// Reecriture du fichier
		try (FileWriter writer = new FileWriter(nomFichier)) {
			for (String l : Listlignes) {
				writer.write(l+ "\n");
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public static String copieBDD(String BDDscan, String ligneBDD, String raison, String utilisePar){
	
		//-------------------------------------------DEFINITIONS DES CONDITIONS----------------------------------------------
		File BDDexist = new File(BDDscan);
		Scanner scan = new Scanner(System.in);
		String exped = null;
		String copi = null;
		List<String> Listexped = new ArrayList<>();

		while(BDDexist.exists()){
			if(BDDexist.exists() == false){
				System.out.println("Ce document n'existe pas");
				break;
			}
			else{
				while(true){
					System.out.println("Choisir " + raison + " (appuyez 0 pour terminer)");
					VoirBDD(BDDscan);
	    			int compteur = scan.nextInt() -1;// int de la ligne
					scan.nextLine();
					if(compteur == -1){
							break;
							}

		//--------------------------------------------------- LECTURE ---------------------------------------------------------
		
					try (BufferedReader reader = new BufferedReader(new FileReader(BDDscan))) {
						int index = 0;
						String ligne;
						Path path = Paths.get(BDDscan);
						long nbrligne = Files.lines(path).count();
					
					//compter le nombre de lignes
					// copier la ligne en exp
					
						while ((ligne = reader.readLine()) != null) {
							if (index == compteur) { 
								ligneBDD = ligne;
								break;
								}
								index++;
								
						}
						if(compteur > nbrligne || compteur < -1){
								System.out.println("Veuillez entrer une ligne valide \n");	
							}	
							String[] copiBDD = ligneBDD.split("\\|"); // coupe la ligne chosie en mots separees par des pipes
							exped = copiBDD[0].trim();// On sait que le Id sera toujours le 1er  mot et l'index est 0 
							if(!Listexped.contains(exped)){
							Listexped.add(exped);}
							else{
								System.out.println(raison +" a déjà été ajoutée");
							}

							copi = String.join("; ", Listexped);
							
							
							
						if(BDDscan == "BDDespece.txt"){
							exped = ligneBDD;
							return exped;
							
						}
						if(utilisePar == "animal" &&  raison == "l'expédition"){
							return exped;
						}
					}	
					catch (Exception e) {
						e.printStackTrace();
					}
					
					
			}
			
			}
		break;
	
		}
		return copi;
	}
		
	public static String regions(String reg){
		Scanner scan = new Scanner(System.in);
		List<String> regionsValides = Arrays.asList(
    	"AFN", "AFW", "AFS", "AFE", "AFC", "AMN", "AMC", "AMS",
    	"CRB", "ASW", "SAS", "ASE", "SEA", "EUN", "EUW", "EUS",
    	"EUE", "NZA", "MLN", "PLN", "MCN", "ANT");

		List<String> regionsChoisies = new ArrayList<>();
		System.out.println("Définissez la ou les régions de l'expédition (tapez 0 pour terminer):");

		while (true) {
    		reg = scan.nextLine().trim().toUpperCase();// mets tout en majuscule et enleve les espaces
    		if (reg.equals("0")) {
        		break;
    		}
    		if (regionsValides.contains(reg)) {
        		if (!regionsChoisies.contains(reg)) {//Si la region n'est pas deja dans la liste et elle est valide alors on l'ajoute
            		regionsChoisies.add(reg);
            		System.out.println("Région ajoutée: " + reg);
        		} else {
            		System.out.println("Région déjà ajoutée.");
        		}
    		} else {
        		System.out.println("Région invalide. Veuillez réessayer.(Voir les indices d'abreviations)");
    		}
		}
		//passer regions en string
		 reg = String.join(",", regionsChoisies);
		 return reg;

	}
	
	public static void AddAnimal(String File)  {
		Scanner scan = new Scanner(System.in);

//-----------------------------------------------------LE NOM COMMUN-----------------------------------------
		String nomcommun = null;
		nomcommun = IDUnique(File, nomcommun, "ce nom commun");

//----------------------------------------------------- LA TAXONOMIE-----------------------------------------
		String lignetax =null;
		String tax = copieBDD("BDDespece.txt",lignetax,"la taxonomie", "animal");// on a besoin d'un seul string car on va tout prendre
		

//--------------------------------------------------LES REGIONS------------------------------------------
		String reg = null;
		reg = regions(reg);

//-------------------------------------------------- REGIME ALIMENTAIRE---------------------------------
		System.out.println("Donnez le regime alimentaire de l'animal");
		String regime = scan.nextLine();

//-------------------------------------------------- STATUT DE CONSERVATION-----------------------------
		System.out.println("Deffinissez le staut de conservation");
		String stat  = scan.nextLine().trim().toUpperCase();
		List<String> statutValides = Arrays.asList("EX","EW","CR","EN","VU","NT","LC","DD","NE");
		                            
		while(!statutValides.contains(stat)) {
		System.out.println("Veuillez entrer une statut de conservation valide (voir les indices d'abreviations)");
			stat  = scan.nextLine();
		}

//-------------------------------------------------EXPEDITION------------------------------------------
		String ligneexp = null;
		String expA = copieBDD("BDDexpedition.txt", ligneexp, "l'expédition", "animal");

//--------------------------------------------------LES ZOOLOGISTES-----------------------------------
		String lignezoo = null;
		String zoo = copieBDD("BDDZoo.txt", lignezoo,"le ou les zoologistes", "animal");
//-------------------------------------------------DEFINTION D'ANIMAL---------------------------------
		Animal animx = new Animal(nomcommun, tax,reg,regime,stat,expA,zoo);
		System.out.println(animx);
//------------------------------------------------ ENREGISTREMENT BDD--------------------------------
		try(FileWriter writer = new FileWriter(File, true)) { // File Writer a deux arguments, la defintion du doc et le boolean qui determine si on peut ajouter des infos
			writer.write(animx  + "\n");
			writer.close();
			System.err.println("Votre animal a été sauvegardee\n");
		}
		catch (Exception e) {// catch permet d'ignorer certains types de problemes et fait que le programme marche apres tout
			System.out.println("Error!");
		}
	}

	public static void AddExpedition(String File)  throws DateTimeParseException{
		Scanner scan = new Scanner(System.in);
//----------------------------------------------ID EXPEDITION---------------------------------------------
		String IdExp = null;
		IdExp= IDUnique("BDDexpedition.txt", IdExp, "ce ID");

//----------------------------------------------NOM EXPEDITION--------------------------------------------
		System.out.println("Donnez le nom de l'expédition:");
		String Nomexp  = scan.nextLine();

//----------------------------------------------ID ZOOLOGISTE---------------------------------------------								
		String expedzoo = null;
		String lignezoo =null;
		expedzoo = copieBDD("BDDZoo.txt",lignezoo, "le ou les zoologiste","Exped");
		
//---------------------------------------------DATE DEBUT ET FIN------------------------------------------
		System.out.println("Donnez la date de debut de l'expedition (format jj/mm/aaaa):");
		String DdebutS = scan.nextLine();

		System.out.println("Donnez la date de fin de l'expedition (format jj/mm/aaaa):");
		String DfinS = scan.nextLine();
//------------------------------------------ TRANSFORMER LE STRING EN DATE---------------------------------
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate Ddebut = LocalDate.parse(DdebutS,format);
		LocalDate Dfin = LocalDate.parse(DfinS, format);
		
//----------------------------------------------------REGIONS----------------------------------------------
		String regexped = null;
		regexped = regions(regexped);

//-------------------------------------------LES ANIMAUX RENCONTREES DANS L'EXPEDITION---------------------------------
		String BDDanimx = null;
		String ligneanimalscan = null;
		BDDanimx = copieBDD("BDDanimal.txt", ligneanimalscan, "le ou les animaux rencontrées", "Exped");
		
			
	Expedition exp = new Expedition(IdExp, Nomexp,expedzoo, Ddebut, Dfin, regexped,BDDanimx);
	System.out.println(exp);

//-------------------------------------------------ENEGISTREMENT DANS BDD----------------------------------------------
	try {
    	FileWriter writer = new FileWriter("BDDexpedition.txt", true);
    	writer.write(exp + "\n");
    	writer.close();
    	System.out.println("Votre expédition a été sauvegardee");
	} catch (Exception e) {
    	System.out.println("Erreur lors de l'enregistrement !");
	}
}

	public static void AddZoo(String File)  {
		Scanner scan = new Scanner(System.in);
//----------------------------------------------------------------ID ZOOLOGISTE----------------------------------
		String Idzoo = null;
		Idzoo = IDUnique(File, Idzoo, "ce ID");
//------------------------------------------------------------- NOM ZOOLOGISTE-----------------------------------
		System.out.println("Donnez le nom du zoologiste");
		String Nomzoo = scan.nextLine();

//---------------------------------------------------ID EXPEDITION DU ZOOLOGISTE---------------------------------
		
		String ligneexp = null;
		String expZ = copieBDD("BDDexpedition.txt", ligneexp, "l'expedition", "Zoo");
//--------------------------------------------------DEFINITION DU ZOOLOGISTE-------------------------------------
		Zoologiste zoo = new Zoologiste(Idzoo, Nomzoo, expZ);
		System.out.println(zoo);

		try(FileWriter writer = new FileWriter(File, true)) { // File Writer a deux arguments, la defintion du doc et le boolean qui determine si on peut ajouter des infos
			writer.write(zoo  + "\n");
			writer.close();
			System.err.println("Votre zoologiste a été sauvegardée");
		}
		catch (Exception e) {// catch permet d'ignorer certains types de problemes et fait que le programme marche apres tout
			System.out.println("Error!");
		}
	}
	
 public static void triTaxonomie(String inputFile) {
        List<String[]> lines = new ArrayList<>();

        // lit + sauvegarde document
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim(); // homogénéise les espaces
                }
                lines.add(parts); //tableau contenant lignes
            }

            // trie alphabetiquement
            lines.sort((a, b) -> {
                for (int i = 0; i < Math.min(a.length, b.length); i++) { //ici i est le rang de taxonomie: 0=embr, 1=clss, etc.
                    int cmp = a[i].compareTo(b[i]);
                    if (cmp != 0) return cmp;
                }
                return Integer.compare(a.length, b.length);
            });

            // imprime en terminal
            String[] prev = null;
            for (String[] curr : lines) {
                StringBuilder output = new StringBuilder();
                for (int i = 0; i < curr.length; i++) {
                    if (prev != null && i < prev.length && curr[i].equals(prev[i])) {
                        output.append(" ".repeat(prev[i].length())); //remplace taxonomie par espaces blanc si au rang i les valeurs sont ==
                    } else {
                        output.append(curr[i]);
                    }
                    if (i < curr.length - 1) {
                        output.append(" | ");
                    }
                }
                System.out.println(output.toString());
                prev = curr;
            }

        } catch (FileNotFoundException e) { //en cas d'erreurs
            System.out.println("fichier non-trouve: " + inputFile);
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier : " + e.getMessage());
        }
    }

	public static boolean Eteindre(){
			return false;
				
	}
}

package pack1;

public class main {
	    public static void main(String[] args) {
	        
	        ProduitAlimentaire pomme = new ProduitAlimentaire("A001", "Pomme", 0.50, 100, "15/12/2024", true);
	        ProduitAlimentaire lait = new ProduitAlimentaire("A002", "Lait", 1.20, 50, "20/11/2024", true);
	        ProduitElectronique smartphone = new ProduitElectronique("E001", "Smartphone", 299.99, 10, 24, "Samsung", true);
	        ProduitElectronique ecouteurs = new ProduitElectronique("E002", "Écouteurs", 49.99, 30, 12, "Sony", false);
	        
	        GestionnaireStock gPomme = new GestionnaireStock(pomme, "Rayon A - Étagère 1");
	        GestionnaireStock gLait = new GestionnaireStock(lait, "Rayon B - Étagère 2");
	        GestionnaireStock gSmartphone = new GestionnaireStock(smartphone, "Rayon C - Vitrine 1");
	        GestionnaireStock gEcouteurs = new GestionnaireStock(ecouteurs, "Rayon C - Vitrine 2");
	        
	        gPomme.effectuerApprovisionnement(50);
	        gSmartphone.effectuerApprovisionnement(5);
	        gPomme.effectuerVente(30);  
	        gSmartphone.effectuerVente(20); 
	        
	        gLait.verifierDisponibilite();
	        gEcouteurs.verifierDisponibilite();
	        
	        gPomme.afficherEtatProduit();
	        gSmartphone.afficherEtatProduit();
	        
	        gLait.afficherPrixTTC();
	        gEcouteurs.afficherPrixTTC();
	        
	        System.out.println("La pomme est-elle périmée au 01/11/2024 ? " + pomme.estPerime("01/11/2024"));
	        System.out.println("Le smartphone est-il sous garantie après 18 mois ? " + smartphone.estSousGarantie(18));
	        System.out.println("Le smartphone est-il sous garantie après 30 mois ? " + smartphone.estSousGarantie(30));
	        
	        Produit[] produits = new Produit[4];
	        produits[0] = pomme;
	        produits[1] = lait;
	        produits[2] = smartphone;
	        produits[3] = ecouteurs;
	        
	        for (int i = 0; i < produits.length; i++) {
	            System.out.println("Produit " + (i+1) + " :");
	            System.out.println("  Type : " + produits[i].getType());
	            System.out.println("  Prix TTC : " + produits[i].calculerPrixTTC() + "€");
	            System.out.println("  Info : " + produits[i]);
	        }
	        
	        for (Produit p : produits) {
	            p.afficherIdentite();
	            System.out.println("  Type : " + p.getType() + ", Prix TTC : " + p.calculerPrixTTC() + "€");
	        }
	        ProduitAlimentaire pomme2 = new ProduitAlimentaire("A001", "Pomme Golden", 0.60, 20, "10/12/2024", true);
	        ProduitAlimentaire pomme3 = new ProduitAlimentaire("A003", "Pomme Granny", 0.55, 15, "20/12/2024", true);
	        
	        System.out.println("Comparaison pomme (A001) avec pomme2 (A001) : " + gPomme.comparerProduits(pomme2));
	        System.out.println("Comparaison pomme (A001) avec pomme3 (A003) : " + gPomme.comparerProduits(pomme3));
	    }
	}



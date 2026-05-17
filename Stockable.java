package pack1;

public interface Stockable {
	void approvisionner(int quantite);
	void vendre(int quantite);
	int getQuantiteEnStock();
	boolean estDisponible();

}

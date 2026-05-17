package pack1;

public interface Identifiable {
	String getid();
	void setid(String id);
	default void afficherIdentite() {
		System.out.println("id produit : "+ getid());
	}
	

}

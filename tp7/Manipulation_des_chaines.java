package prj;

public class Manipulation_des_chaines {
	public static void main(String[] args) {
		String ville="Mahdia";
		String activite="Visite guidee";
		String texte="Java et la POO";
		int duree = 120;
		//1
		System.out.println(ville.length()); 
		//2
		System.out.println(ville.charAt(0));
		//3
		System.out.println(ville.substring(0,3));
		//4
		System.out.println(activite +' '+ ville);
		//5
		System.out.println(ville.equals(texte));
		//6
		String s = String.valueOf(duree);
		System.out.println(s);
		//7
		int n = Integer.parseInt("2024");
		System.out.println(n);
		//8
		System.out.println(ville.toUpperCase());
		//9
		String copieVille = ville;
		System.out.println(copieVille);

}
}

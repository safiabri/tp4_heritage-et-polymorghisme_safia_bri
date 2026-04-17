package tp4;

public class CompteEpargne extends Compte {
	private double tauxIntenet;
public CompteEpargne( String numero, String titulaire, double solde, double tauxIntenet ) {
	super(numero,titulaire,solde);
	this.tauxIntenet =tauxIntenet;
	
}

public void calculerInternet(double interet) {
	interet =+ solde;
}

public void retirer(double interet) {
	if(solde >= interet) {
		interet =- solde;	
	}else {
		System.out.print("le solde n'est pas insuffisant");
	}
	
}

}

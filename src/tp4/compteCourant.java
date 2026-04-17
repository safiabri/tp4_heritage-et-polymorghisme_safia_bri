package tp4;

public class compteCourant extends Compte{
private double decouvertAutorise;

 public compteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
	 super(numero,titulaire,solde);
	 this.decouvertAutorise =decouvertAutorise;
	 
 }
 
 public void retirer(double d, double m) {
	if( solde -m >= -d) {
	 solde -= m;
 }else {
	 System.out.print("impossible");
 }
 }
	
 
 @Override
	
	
	public void afficher() {
		super.afficher();
		System.out.print("decouvert :"+decouvertAutorise);
	}
 }


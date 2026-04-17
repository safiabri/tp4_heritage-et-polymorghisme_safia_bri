package tp4;

public class ComptePremium extends Compte{
	private double plafondRetrait;
public ComptePremium( String numero, String titulaire, double solde,double platfondRetrait) {
	super(numero,titulaire,solde);
	this.plafondRetrait=platfondRetrait;
	
}
public void retirer(double m, double plafond) {
	if(m >= plafond) {
		System.out.print("impossible de retrait");
}else {
	super.retirer(m);
	
}
}
}

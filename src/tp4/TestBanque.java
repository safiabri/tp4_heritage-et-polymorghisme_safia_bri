 
package tp4;
 
public class TestBanque {
    public static void main(String[] args) {

        Compte[] comptes = new Compte[4];

        comptes[0] = new compteCourant("1", "safia bri", 10, 1);
        comptes[1] = new CompteEpargne("2", "fatima bri", 2000, 0.1);
        comptes[2] = new ComptePremium("3", "el hassane bri", 550, 60);
        comptes[3] = new compteCourant("4", "said bri", 300, 4);

    
        for (int i = 0; i< comptes.length; i++) {
            comptes[i].deposer(100);
            comptes[i].retirer(20);
            comptes[i].afficher();
    }
        
        for (int i = 0; i< comptes.length; i++) {
            if (comptes[i] instanceof CompteEpargne) {
                comptes[i].afficher();
                System.out.println("Compte Epargne");
            }
        }
        
     Compte c= new compteCourant("4", "safia", 66, 0.13);
	 compteCourant cc =(compteCourant) c;
}
    
}


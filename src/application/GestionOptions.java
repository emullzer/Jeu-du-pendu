 package application;

public class GestionOptions {
	
	public enum Potence{
		PENDU("pendu"), 
		TRACTEUR("tracteur");
		 
		private final String texte;

		    Potence(String texte) {
		        this.texte = texte;
		    }

		    @Override
		    public String toString() {
		        return texte;
		    }
		}
		

    private double taillePolice;
    private String dico;
    private Potence potence;
    private boolean ecran;

   public GestionOptions() {
	   setTaillePolice(40);
	   setDico("src/ressources/dico.txt");
	   setPotence(Potence.PENDU);
	   setPleinEcran(false);
   }

	public void setTaillePolice(double taille) {
        this.taillePolice = taille;
        
    }

    public double getTaillePolice() {
        return taillePolice;
    }
    
    public void setDico(String dico)
    {
    	this.dico = dico;
    }
    
    public String getDico()
    {
    	return this.dico;
    }

    public void setPotence(Potence p)
    {
    	this.potence = p;
    }
    
    public Potence getPotence()
    {
    	return this.potence;
    }
    
    public boolean isPleinEcran()
    {
    	return ecran;
    }
    
    public void setPleinEcran(boolean ecran)
    {
    	this.ecran = ecran;
    }
    
    
}

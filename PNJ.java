
/**
 * Décrivez votre classe PNJ ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class PNJ
{
    private String aNom;
    private String aPhrase;
    private boolean aTalk;
    
    PNJ (final String pNom, final String pPhrase, final boolean pTalk){
        this.aNom = pNom;
        this.aPhrase = pPhrase;
        this.aTalk = pTalk;
    }
    
    public String getPhrase (){
        return this.aPhrase;
    }
    
    public boolean getTalk (){
        return this.aTalk;
    }
    
    public String getNom(){
        return this.aNom;
    }
}

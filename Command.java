 /**
 * Class qui gere la creation des commandes 
 */
public class Command
{
    private CommandWord aCommandWord; // attribut qui represente le premier mot de la commande
    private String aSecondWord; // attribut qui represente le deuxieme mot de la commande
    
    /**
     * Constructeur qui crée une commande 
     * @param pPremierMot prend une String qui correspond au premier mot de la commande
     * @param pDeuxiemeMot prend une String qui correspond au second mot de la commande
     */
    public Command(final CommandWord pPremierMot, final String pDeuxiemeMot){
        this.aCommandWord = pPremierMot;
        this.aSecondWord = pDeuxiemeMot;
    }
    
    /**
     * Accesseur qui recupere la String du premier mot de la commande courante
     * @return retourne la String du premier mot
     */
    public CommandWord getCommandWord(){
        return this.aCommandWord;
    }
    
    /**
     * Accesseur qui recupere la String du second mot de la commande courante
     * @return retourne la String du second mot
     */
    public String getSecondWord(){
        return this.aSecondWord;
    }
    
    /**
     * Fonction qui permet de savoir si une commande a un second mot
     * @return retourne false si la commande courante n'a pas de second mot sinon retourne true
     */
    public boolean hasSecondWord(){
        return (this.aSecondWord != null);
    }
    
    /**
     * Fonction qui permet de savoir si un mot/phrase a ete tapee sur la console .
     * @return retourne true si il n'y a pas de mot qui a ete tapee dans la console sinon retourne false
     */
    public boolean isUnknown(final String pMot){
        return (this.aCommandWord == CommandWord.UNKNOWN);
    }
    
} // Command

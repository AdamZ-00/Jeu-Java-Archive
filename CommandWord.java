
/**
 * Representation de toute les commandes valides pour le jeu.
 */
public enum CommandWord
{
    GO("go"), QUIT("quit"), HELP("help"), INVENTORY("inventory"), EAT("eat"), LOOK("look"), TAKE("take"), DROP("drop"), TEST("test"), BACK("back"), CHARGE("charge"), FIRE("fire"), OPEN("open"), CLOSE("close"), ALEA("alea"), TALK("talk"),MOVE("move"), UNKNOWN("?");
    
    private String aCommandString; // commande sous forme de chaine de caracteres
    
    /**
     * Constructeur qui initialise avec le mot correspondant a la commande
     * @param pCommandString prend une la string de la commande en parametre.
     */
    CommandWord (final String pCommandString){
        this.aCommandString = pCommandString;
    }
    
    /**
     * @return retourne la commande sous forme de String
     */
    public String toString(){
        return this.aCommandString;
    }
}

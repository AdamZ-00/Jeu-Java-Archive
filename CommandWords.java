import java.util.HashMap;

/**
 * Class qui gere les commandes
 */
public class CommandWords
{
    
    private HashMap <String, CommandWord> aValidCommands; // Lie un mot a une commande
    
    public CommandWords(){
        this.aValidCommands = new HashMap <String, CommandWord>();
        for (CommandWord vCommand : CommandWord.values()){
            if (vCommand != CommandWord.UNKNOWN){
                this.aValidCommands.put (vCommand.toString(), vCommand);
            }
        }
    }
    
    /**
     * Fonction qui verifie si le mot tapee dans la console est une commande valide
     * @return retourne vrai si le mot tapee dans la console est une commande valide sinon retourne faux
     */
    public boolean isCommand( final String pString ) // vérifie si pString (chaine de caractere ecrire par le joueur) est contenu dans les commandes valides
    {
        return (this.aValidCommands.containsKey(pString));
    } 
    
    /**
     * Fonction qui va recupere toutes les commandes disponible 
     * @return retourne une String aves toutes les commandes disponible
     */
    public String getCommandList(){
        String vCommandList = "";
        for (String vCommand : this.aValidCommands.keySet()){
            vCommandList += vCommand + " ";
        }
        return vCommandList;
    }
    
    /**
     * Fonction qui recupere la CommandWord associe a la commande entree en parametre
     * @param pCommandWord prend une String qui correspond a la commande tapee par le joueur
     * @return retourne la CommandWord correspondant a la String d'entree, ou inconnue si la commande tapee n'est pas valide
     */
    public CommandWord getCommandWord (final String pCommandWord){
        CommandWord vCommand = this.aValidCommands.get(pCommandWord);
        if(vCommand == null) {
            return CommandWord.UNKNOWN;
        }
        return vCommand;
        
    }
} // CommandWords

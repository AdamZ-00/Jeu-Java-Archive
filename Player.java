import java.util.HashMap;
import java.util.Stack;

/**
 * Cette classe permet de cree les joueurs et les actions que
 * ceux-ci peuvent faire.
 * Chaque joueur sauvergarde son lieu, son parcours, ses items,
 * son nom et le poids total qu'il peux encore porte.
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 */
public class Player
{
    private Room  aCurrentRoom; // represente le lieu ou se trouve le joueur
    private Stack <Room> aPreviousRoom; // represente le chemin parcouru par le joueur
    private ItemList aItems; // represente la liste d'item que possede le joueur
    private String aName; // represente le pseudo du joueur
    private int   aPoids; // represente le poids maximum d'objet que peux porter le joueur
    
    /**
     * Cree un joueur avec ses attributs.
     * @param pName prend une String qui correspond au pseudo du joueur.
     * @param pPoids prend un int qui correspond au poids 
     * maximum d'objet que peux porter le joueur.
     */
     Player (final String pName, final int pPoids){
        this.aItems = new ItemList();
        this.aPoids = pPoids;
        this.aPreviousRoom = new Stack <Room>();
        this.aName = pName;
    }
    
    /**
     * Modifie le lieu actuel du joueur.
     * @param pRoom prend une Room qui correspond a la 
     * prochaine valeur du lieu actuel du joueur courant.
     */
    public void setCurrentRoom(final Room pRoom){
        this.aCurrentRoom = pRoom;
    }
    
    /**
     * Recupere la valeur du lieu actuel.
     * @return retourne le lieu actuel du joueur courant.
     */
    public Room getCurrentRoom(){
        return this.aCurrentRoom;
    }
    
    /**
     * Change le lieu actuel grace au la direction prise en parametre.
     * @param pDirection String qui correspond a la direction 
     * dans la quelle le joueur veux aller.
     * @return retourne vrai si le joueur change de lieu sinon retourne faux.
     */
    public boolean goNextRoom(final String pDirection){
        if (this.aCurrentRoom.getDoor(pDirection) == null){
            this.aPreviousRoom.push (this.aCurrentRoom);
            this.aCurrentRoom = this.aCurrentRoom.getExit(pDirection);
            return true;
        }
        else if ((this.aCurrentRoom.getDoor(pDirection).getOpenClose()) && this.aCurrentRoom.getDoor(pDirection).getItemDoor() == null){
            this.aPreviousRoom.clear();
            this.aCurrentRoom.getDoor(pDirection).setOpenClose(false);
            this.aCurrentRoom = this.aCurrentRoom.getExit(pDirection);
            return true;
        }
        else if (this.aCurrentRoom.getDoor(pDirection).getOpenClose()){
            this.aPreviousRoom.push (this.aCurrentRoom);
            this.aCurrentRoom = this.aCurrentRoom.getExit(pDirection);
            return true;
        }
        return false;
    }
    
    /**
     * Teste si le joueur peut aller dans le lieu precedent.
     * @return retourne 1 si le joueur est retourne dans le lieu precedent,
     * sinon si le joueur n'a pas pu retourne dans le lieu precedent retourne 2.
     * Sinon si il n'existe pas de lieu precedent retourne 3.
     */
    public int goBack(){
        if (!this.aPreviousRoom.empty() && this.aCurrentRoom.isExit(this.aPreviousRoom.peek())){
            if (this.aCurrentRoom.getDoor(this.aCurrentRoom.getRoomDirection(this.aPreviousRoom.peek())) == null){ // regarde si il y a une porte 
              this.aCurrentRoom = this.aPreviousRoom.pop();
              return 1;  
            }
            else if (this.aCurrentRoom.getDoor(this.aCurrentRoom.getRoomDirection(this.aPreviousRoom.peek())).getOpenClose()){ // regarde si la porte est ouverte/fermee
              this.aCurrentRoom = this.aPreviousRoom.pop();
              return 1;  
            }
            return 2;
        }
        return 3;
    }
    
    /**
     * Permet au joueur de prendre un item si il existe, 
     * sinon affiche un message d'erreur.
     * @param pCommand prend une Command qui correspond a la 
     * commande entree par le joueur.
     * @return retourne une String avec l'item que le joueur a 
     * ramasser et le poids total qu'il reste au joueur.
     */
    public String takeItem(final Command pCommand){
        if (this.aCurrentRoom.getItemRoom(pCommand.getSecondWord()) == null){
            return "The item you want to take is not in this room or does not exist.";
        }
        else if (this.aCurrentRoom.getItemRoom(pCommand.getSecondWord()).getPoids() <= this.aPoids){
            this.aPoids += -(this.aCurrentRoom.getItemRoom(pCommand.getSecondWord()).getPoids());
            this.aItems.addItem(pCommand.getSecondWord(),this.aCurrentRoom.getItemRoom(pCommand.getSecondWord()));
            this.aCurrentRoom.removeItemRoom(pCommand.getSecondWord());
            return "You took the item : " + pCommand.getSecondWord() + " Total weight still available : " + this.aPoids;
        }
        else return "The weight of the item you are taking is too heavy";
        }
    
    /**
     * Permet au joueur de deposer un item si il est en sa possession.
     * @param pCommand prend une Command qui correspond a la 
     * commande entree par le joueur.
     * @return retourne une String avec l'item depose et le 
     * poids total qu'il reste au joueur.
     */
    public String dropItem (final Command pCommand){
        if (this.aItems.getItem(pCommand.getSecondWord()) == null){
            return "The object you want to drop is not in your possession.";
        }
        this.aPoids += this.aItems.getItem(pCommand.getSecondWord()).getPoids();
        this.aCurrentRoom.addItemRoom(pCommand.getSecondWord(),this.aItems.getItem(pCommand.getSecondWord()));
        this.aItems.removeItem(pCommand.getSecondWord());
        return "You dropped this item : " + pCommand.getSecondWord() + " Total weight still available : " + this.aPoids;
    }
    
    /**
     * Recupere l'inventaire du joueur.
     * @return retourne l'inventaire du joueur.
     */
    public String inventairePlayer (){
        return this.aItems.getInventaireString();
    }
    
    /**
     * Test si le joueur peux manger l'item et si il a y un pouvoir spéciale.
     * @param pCommand prend une Command qui correspond a la 
     * commande tapee par le joueur.
     * @return retourne une String avec l'item que le joueur a pris, 
     * le pouvoir speciale de cette item et le poids que peux 
     * encore portee le joueur.
     */
    public String eatPlayer(final Command pCommand){
        if (this.aItems.getItem(pCommand.getSecondWord()) == null){
            return "You don't have the item you want to eat";
        }
        else if (!pCommand.getSecondWord().equals("potion")){
            return "The item you are trying to eat is not or cannot be eaten";
        }
        this.aPoids += this.aItems.getItem(pCommand.getSecondWord()).getPoids();
        this.aItems.removeItem(pCommand.getSecondWord());
        this.aPoids += 300;
        return "Your max weight increase by 300. You can now carry " + this.aPoids;  
    }
    
    /**
     * Regarde si le joueur a le beamer, si le joueur est en possession
     * du beamer charge dans celui-ci le lieu actuel. Sinon retourne
     * un message d'erreur.
     * @return retourne une String avec les informations 
     * concernant le beamer.
     */
    public String chargePlayer (){
        if (this.aItems.getItem("beamer") == null){
            return "You don't have the beamer";
        }
        Beamer vBeamer = (Beamer)this.aItems.getItem("beamer");        
        vBeamer.setChargedRoom (this.aCurrentRoom);
        return "You charged this room in your beamer ";
    }
    
    /**
     * Regarde si le joueur a le beamer, si le joueur la et qu'il
     * n'a pas charge (sauvergarder) de room affiche un message sinon
     * teleporte le joueur au lieu charge.
     * @return retourne une String avec les informations concernant
     * le beamer.
     */
    public String firePlayer (){
        if (this.aItems.getItem("beamer") == null){
            return "You don't have the beamer";
        }
        Beamer vBeamer = (Beamer)this.aItems.getItem("beamer");        
        if (vBeamer.getChargedRoom() == null){
            return "You need to charge your beamer to fire with it";
        }
        this.aPreviousRoom.push (this.aCurrentRoom);
        this.aCurrentRoom = vBeamer.getChargedRoom();
        return "You fire with your beamer" + "\n" + this.aCurrentRoom.getLongDescription();
    }
    
    /**
     * Regarde si dans la direction passe en parametre, il y a
     * une porte si c'est le cas regarde si elle est ferme.
     * Si il est ferme le joueur ouvre la porte.
     * @return retourne une String avec les informations concernant 
     * la porte vers laquelle le joueur se dirige.
     */
    public String openDoor(final String pDirection){
        if (this.aCurrentRoom.getDoor(pDirection) == null){
            return "there are no door";
        }
        else if (this.aCurrentRoom.getDoor(pDirection).getOpenClose()){
            return "this door is already open";
        }
        else if (this.aItems.haveItem(this.aCurrentRoom.getDoor(pDirection).getItemDoor())){
            this.aCurrentRoom.getDoor(pDirection).setOpenClose(true);
            return "You open the door, you can now acces to the next room";
        }
        return "You don't have the key to open this door, find it !";
    }
    
    /**
     * Regarde si dans la direction passe en parametre, il y a
     * une porte si c'est le cas regarde si elle est ouverte.
     * Si il est ouverte le joueur ferme la porte.
     * @return retourne une String avec les informations concernant 
     * la porte vers laquelle le joueur se dirige.
     */
    public String closeDoor (final String pDirection){
        if (this.aCurrentRoom.getDoor(pDirection) == null){
            return "there are no door";
        }
        else if (!this.aCurrentRoom.getDoor(pDirection).getOpenClose()){
            return "this door is already close";
        }
        else if (this.aItems.haveItem(this.aCurrentRoom.getDoor(pDirection).getItemDoor())){
            this.aCurrentRoom.getDoor(pDirection).setOpenClose(false);
            return "You close the door, you can't go to the previous room";
        }
        return "You don't have the key to close this door, find it !";
    }
    
    public ItemList getItemList (){
        return this.aItems;
    }
} // Player

import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.ArrayList;

/**
 * Cette classe permet de cree les lieux ainsi que la map du jeu.
 * Chaque lieu aura une description, des sorties (d'autres Room),
 * une image, une liste d'item et peut avoir une porte.
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 */
public class Room
{
    private String aDescription; // represente la description du lieu
    private HashMap<String, Room> aExits; // represent l'ensemble des sorties d'un lieu
    private String aImageName;// represente le nom de l'image du lieu
    private ItemList aItems;// represent l'ensemble des items d'un lieu
    private HashMap<String, Door> aDoors;// represente l'ensemble des portes d'un lieu
    private ArrayList <PNJ> aPNJ;
    
    /**
     * Initialise un lieu (Room) avec une description, une HashMap de sorties, 
     * une image, une liste d'item et une HashMap de portes.
     * @param pDescription prend une String en parametre.
     * @param pImage prend une String en parametre.
     */
     public Room (final String pDescription, final String pImage){
        this.aDescription = pDescription;
        this.aExits = new HashMap<String, Room>();
        this.aImageName = pImage;
        this.aItems = new ItemList();
        this.aDoors = new HashMap<String, Door>();
        this.aPNJ = new ArrayList <PNJ>();
    }
    
    /**
     * Associe dans la HashMap (String, Room) du lieu courant, 
     * une direction avec un lieu. Permet d'initialise les 
     * sorties du lieu courant.
     * @param pDirection prend une String en parametre.
     * @param pNeighboor prend une Room en parametre;
     */
    public void setExits (final String pDirection, final Room pNeighbor){
        this.aExits.put(pDirection, pNeighbor);
    }
    
    /**
     * Associe dans la HashMap (String, Door) du lieu courant 
     * une direction avec une porte.
     * @param pDirection prend une String en paramtre.
     * @param pDoor prend une Door en parametre.
     */
    public void setDoors (final String pDirection, final Door pDoor){
        this.aDoors.put(pDirection, pDoor);
    }
    
    /**
     * Accesseur qui recupere un lieu en fonction de la direction 
     * et du lieu courant.
     * @param pDirection prend une String en parametre.
     * @return retourne une Room qui correspond a une sortie.
     */
    public Room getExit (final String pDirection){
        return this.aExits.get(pDirection);
    }
    
    /**
     * Accesseur qui recupere une porte en fonction de la direction
     * et du lieu courant.
     * @param pDirection prend eune String en parametre.
     * @return retourne une porte (Door).
     */
    public Door getDoor (final String pDirection){
        return this.aDoors.get (pDirection);
    }
    
    /**
     * Recupere toute les sorties du lieu courant
     * @return retrourne une String avec toute les sorties
     */
    public String getExitString(){
        String vExit = "Exits: ";
        Set <String> vKeys = this.aExits.keySet();
        for (String vExits : vKeys){
            vExit += " " + vExits;
        }
        return vExit;
    }
    
    /**
     * Recupere la description, les sorties et les items du lieu courant.
     * @return retourne une String avec toute les informations du lieu courant
     */
    public String getLongDescription(){
        return "You are " + this.aDescription + "\n" + getExitString() + "\n" + getItemString() + "\n" + getPNJString();
    }
    
    /**
     * Recupere la description de l'image correspondant au lieu
     * @return retourne une String avec la description de l'image
     */
    public String getImageName(){
        return this.aImageName;
    }
    
    /**
     * Ajoute un item a la liste d'item en fonction des parametres.
     * @param pNom prend une String qui correspond au nom de l'item.
     * @param pItem prend un Item qui correspond a l'item qu'on 
     * veux ajouter a la liste d'item.
     */
    public void addItemRoom(final String pNom, final Item pItem){
        this.aItems.addItem (pNom, pItem);
    }
    
    /**
     * Retire un item de la liste d'item.
     * @param pNom prend une String qui correspond la cle de 
     * l'item que l'on veux retirer.
     */
    public void removeItemRoom (final String pNom){
        this.aItems.removeItem (pNom);
    }
    
    /**
     * Recupere un item dans la liste. 
     * @param pNom prend une String qui correspond a la cle 
     * de l'item que l'on veux retourner.
     * @return retourne un item en fonction de la cle entree en parametre.
     */
    public Item getItemRoom (final String pNom){
        return this.aItems.getItem (pNom);
    }
    
    /**
     * Recupere la liste des items dans le lieu courant.
     * @return retourne une String avec tout les items du lieu courant.
     */
    public String getItemString(){
        return this.aItems.getItemString();
    }
    
    /**
     * Regarde si la Room entrer en parametre est une sortie du
     * lieu courant.
     * @param pRoom prend une Room en parametre.
     * @return retourne vrai si la sortie existe sinon retourne faux.
     */
    public boolean isExit(final Room pRoom){
        Set <String> vKeys = this.aExits.keySet();
        for (String vExits : vKeys){
            if (this.aExits.get(vExits) == pRoom)
                return true;
        }
        return false;
    }
    
    /**
     * Recupere la direction qui correspond a la Room entree en 
     * parametre par rapport au lieu courant.
     * @param pRoom prend une Room en parametre.
     * @return retourne une String (direction).
     */
    public String getRoomDirection (final Room pRoom){
       Set <String> vKeys = this.aExits.keySet();
       for (String vExits : vKeys){
          if (this.aExits.get(vExits) == pRoom)
          return vExits;
        }
       return null; 
    }
    
    public void addPNJ (final PNJ pPNJ){
        this.aPNJ.add(pPNJ);
    }
    
    public void removePNJ (final PNJ pPNJ){
        this.aPNJ.remove(pPNJ);
    }
    
    public ArrayList getPNJList(){
        return this.aPNJ;
    }
    
    public String getPNJString (){
      if (this.aPNJ.isEmpty()){
            return "No PNJ here.";
        }
      String vPNJ = "PNJ: ";
      for (PNJ pnj : this.aPNJ){
          vPNJ += pnj.getNom() + " ";
      }
      return vPNJ;
    }
    
    public String getAutoTalkPNJString(){
      String vPNJ = "";
      for (PNJ pnj : this.aPNJ){
          if (!pnj.getTalk()){
              vPNJ += pnj.getNom() + " : " + pnj.getPhrase() + "\n";
          }
      }
      return vPNJ;
    }
    
    public String getSinglePNJTalk (final String pString){
      for (PNJ pnj : this.aPNJ){
          if (pnj.getNom().equals(pString)){
              String vPNJ = pnj.getNom() + " : " + pnj.getPhrase();
              return vPNJ;
          }
      }
      return "The person you are trying to get to speak does not exist or has been miswritten.";
    }
    
    public PNJ getPNJ (final String pString){
        for (PNJ pnj : this.aPNJ){
          if (pnj.getNom().equals(pString)){
              return pnj;
          }
      }
      return null;
    }
 } // Room

import java.util.HashMap;
import java.util.Set;

/**
 * Classe qui gere les items grace a une collection (HashMap).
 * 
 * @author  Adam Z.
 * @version (Avril 2022)
 */
public class ItemList
{
    private HashMap <String, Item> aItemList; // represente une HashMap d'item avec <String, Item> 
    
    /**
     * Constructeur qui cree une HashMap avec une cle : String 
     * et sa valeur associe : Item.
     */
    public ItemList(){
        this.aItemList = new HashMap <String, Item>();
    }
    
    /**
     * Met dans la HashMap, l'association cle (String), valeur (Item).
     * @param pNom prend un nom qui correspond a la cle dans la HashMap.
     * @param pItem prend un item qui correspond a la valeur dans la HashMap.
     */
    public void addItem(final String pNom, final Item pItem){
        this.aItemList.put (pNom, pItem);
    }
    
    /**
     * Retire de la HashMap la valeur (item) grace a la cle (String).
     * @param pNom prend une String qui correspond a la cle dans la HashMap.
     */
    public void removeItem (final String pNom){
        this.aItemList.remove(pNom);
    }

    /**
     * Recupere la valeur (item) en fonction de la cle (String). 
     * @param pNom prend une String qui correspond a la cle dans la HashMap.
     * @return retourne la valeur : Item associe a la cle : String.
     */
    public Item getItem (final String pNom){
        return this.aItemList.get(pNom);
    }
    
    /**
     * Recupere la liste des items dans le lieu.
     * @return retourne une String avec la liste d'item du lieu.
     */
    public String getItemString(){
        if (this.aItemList.isEmpty()){
            return "No item here.";
        }
        String vItem = "Item(s): ";
        Set <String> vKeys = this.aItemList.keySet();
        for (String vItems : vKeys){
            vItem += " " + vItems;
        }
        return vItem;
    }
    
    /**
     * Recupere la liste des items qu'a le joueur et le poids 
     * total de ses items.
     * @return retourne sous forme de String la liste d'items 
     * contenu dans le joueur ainsi que le poids total de ses 
     * items.
     */
    public String getInventaireString(){
        if (this.aItemList.isEmpty()){
            return "You don't have any items";
        }
        String vItem = "Item(s): ";
        int vPoids = 0;
        Set <String> vKeys = this.aItemList.keySet();
        for (String vItems : vKeys){
            vItem += " " + vItems;
            vPoids += aItemList.get(vItems).getPoids();
        }
        return vItem + " / Total weight : " + vPoids;
    }
    
    /**
     * Regarde si l'Item passe en parametre est contenue dans
     * la HashMap d'item.
     * @return retourne vrai si l'item est dans la HashMap sinon
     * retourne faux.
     */
    public boolean haveItem(final Item pItem){
        return this.aItemList.containsValue(pItem);
    }
} // ItemList

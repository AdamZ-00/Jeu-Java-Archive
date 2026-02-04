
public class Door
{
    private Item aItem;
    private boolean aOpenClose;
    
    public Door(final Item pItem, final boolean pBoolean)
    {
        this.aItem = pItem;
        this.aOpenClose = pBoolean;
    }
    
    public Item getItemDoor(){
        return this.aItem;
    }
    
    public void setItemDoor(final Item pItem){
        this.aItem = pItem;
    }
    
    public boolean getOpenClose(){
        return this.aOpenClose;
    }
    
    public void setOpenClose(final boolean pBoolean){
        this.aOpenClose = pBoolean;
    }
}

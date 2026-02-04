import java.util.ArrayList;

public class TransporterRoom extends Room
{
    private RoomRandomizer aRandomRoom;
    private int aAleaInteger;
    
    public TransporterRoom(final String pDescription, final String pImage, final ArrayList pList){
        super(pDescription, pImage);
        this.aRandomRoom = new RoomRandomizer (pList);
        this.aAleaInteger = -1;
    }
    
    @Override public Room getExit (final String pDirection){
        if (super.getExit(pDirection) != null){
        if (aAleaInteger == -1)
        return this.aRandomRoom.randomRoom();
        else 
        return (Room) this.aRandomRoom.getList().get(aAleaInteger);
        }
        return null;
    }
    
    public void setAleaInteger (final int pNombre){
        this.aAleaInteger = pNombre;
    }
}

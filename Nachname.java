//Erstellen Sie ein neues GitHub-Repository nachname_hotel.
//
public class Nachname
{
    private String name;
    private int zimmer;
    private boolean pool;
    
    public String getName(){
        return name;
    }
    
    public int getZimmer(){
        return zimmer;
    }
    
    public boolean getPool(){
        return pool;
    }
    
    public void setName(String neuName){
        name = neuName;
    }
    
    public void setZimmer(int neuZimmer){
        zimmer = neuZimmer;
    }
    
    public void setPool(boolean neuPool){
        pool = neuPool;
    }
    
}
package v2;
import java.util.*;
public final class Fight {
    private final Map<UUID,Integer> pops=new HashMap<>();
    private final Map<UUID,Long> hits=new HashMap<>();
    UUID rival;
    String label="";
    public int count(UUID id){return pops.getOrDefault(id,0);}
    public void focus(UUID id,String name){rival=id;label=name;}
    public void pop(UUID id,String name,boolean self){
        pops.merge(id,1,Integer::sum);
        hits.remove(id);
        if(!self && rival==null)focus(id,name);
    }
    public void damage(UUID id,boolean mine,long now){
        if(mine)hits.put(id,now);else hits.remove(id);
    }
    public void death(UUID id,long now,boolean reset){
        Long last=hits.remove(id);
        if(reset && last!=null && now>=last && now-last<=1000)clear();
    }
    public void clear(){pops.clear();hits.clear();rival=null;label="";}
}

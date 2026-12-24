package v2;
import java.util.*;
final class Roster {
 record Row(UUID id,String name){}
 final List<Row> rows=new ArrayList<>();
 boolean selfOnly;
 void toggle(){selfOnly=!selfOnly;}
 List<Row> visible(){return selfOnly&&!rows.isEmpty()?rows.subList(0,1):rows;}
 void start(UUID self,String nick){rows.clear();rows.add(new Row(self,nick));}
 void add(UUID id,String nick,double distanceSquared,boolean alive,boolean spectator){
  if(alive&&!spectator&&distanceSquared<=4900&&!id.equals(rows.getFirst().id()))rows.add(new Row(id,nick));
 }
 void sort(){rows.subList(1,rows.size()).sort(Comparator.comparing(Row::name,String.CASE_INSENSITIVE_ORDER));}
 static int position(double fraction,int available){return (int)Math.round(Math.clamp(fraction,0,1)*Math.max(0,available));}
 static int textX(int width,int pixels){return width/2-pixels/2;}
}

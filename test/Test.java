package v2;
import java.util.UUID;
public class Test {
 public static void main(String[] args){
  Fight f=new Fight(); UUID a=UUID.randomUUID(),b=UUID.randomUUID(),c=UUID.randomUUID();
  f.pop(a,"me",true); assert f.rival==null;
  f.pop(b,"same",false);f.pop(b,"same",false);f.pop(c,"same",false);
  assert f.rival.equals(b)&&f.count(b)==2&&f.count(a)==1&&f.count(c)==1;
  f.damage(b,true,1);f.damage(b,false,2);f.death(b,3,true);assert f.count(b)==2;
  f.damage(b,true,1);f.death(b,2000,true);assert f.count(a)==1;
  f.damage(b,true,20);f.death(b,21,false);assert f.count(a)==1;
  f.damage(b,true,30);f.pop(b,"same",false);f.death(b,31,true);assert f.count(b)==3;
  f.damage(b,true,40);f.death(b,41,true);assert f.rival==null&&f.count(a)+f.count(b)+f.count(c)==0;
  Roster r=new Roster();
  f.pop(b,"old",false);f.pop(b,"old",false);
  r.start(a,"me");r.add(b,"old",4900,true,false);r.add(c,"zero",40,true,false);r.add(a,"me",0,true,false);r.sort();
  assert r.rows.size()==3&&r.rows.getFirst().id().equals(a)&&f.count(c)==0;
  r.start(a,"me");r.add(b,"old",4900.1,true,false);r.add(c,"hidden",5,true,true);assert r.rows.size()==1;
  r.add(b,"new",4800,true,false);assert r.rows.size()==2&&f.count(r.rows.get(1).id())==2;
  f.clear();assert f.count(b)==0&&r.rows.size()==2;
  assert Roster.position(-1,500)==0&&Roster.position(.5,500)==250&&Roster.position(2,500)==500;
  assert Roster.textX(960,6)==477&&Roster.textX(960,12)==474;
  r.start(a,"me");
  for(int i=0;i<100;i++)r.add(new UUID(0,i),"NPC"+i,1,true,false);
  r.add(b,"player",4,true,false);r.sort();
  assert r.visible().size()==102;
  r.toggle();assert r.visible().size()==1&&r.visible().getFirst().id().equals(a);
  f.pop(b,"player",false);f.pop(a,"me",true);
  r.start(a,"me");r.add(b,"player",4900,true,false);r.sort();
  assert r.visible().size()==1&&f.count(a)==1;
  r.toggle();assert r.visible().size()==2&&f.count(r.visible().get(1).id())==1;
  r.toggle();r.rows.clear();assert r.visible().isEmpty();
  System.out.println("F9 crowded roster, hidden counts and restoration passed");
  System.out.println("Fight, 70-block roster, re-entry, reset and layout tests passed");
 }
}

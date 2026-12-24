package v2;
import net.minecraft.*;
import java.util.*;
import java.nio.file.*;
import net.fabricmc.loader.api.FabricLoader;
public final class Counter {
 static final Fight fight=new Fight();
 static final String[] keys={"enabled","duel","names","tab","kill","death","round","inventory","xp","colors","separator","showPops"};
 static final boolean[] opt={true,true,true,true,true,true,false,true,false,true,true,false};
 static int pos,lang,stock;
 static final Roster roster=new Roster();
 static double px=.98,py=.5;
 static int size=100,opacity=20,tint=0;
 static double value(Properties p,String k,double def,double min,double max){
  try{double n=Double.parseDouble(p.getProperty(k));return Double.isFinite(n)?Math.clamp(n,min,max):def;}catch(Exception ex){return def;}
 }
 static final Path path=FabricLoader.getInstance().getConfigDir().resolve("totemcounter-v2.properties");
 static {
  if(Files.exists(path))try(var in=Files.newInputStream(path)){
   Properties p=new Properties();p.load(in);
   for(int i=0;i<keys.length;i++)if(p.containsKey(keys[i]))opt[i]=Boolean.parseBoolean(p.getProperty(keys[i]));
   roster.selfOnly=Boolean.parseBoolean(p.getProperty("selfOnly","false"));
   pos=Math.floorMod(Integer.parseInt(p.getProperty("position","0")),5);
   px=value(p,"hudX",pos==4?.5:pos%2==0?.01:.99,0,1);
   py=value(p,"hudY",pos==4?.8:pos<2?.01:.5,0,1);
   size=(int)value(p,"size",100,60,180);
   opacity=(int)value(p,"opacity",20,0,100);
   tint=(int)value(p,"tint",0,0,5);
   lang=Math.floorMod(Integer.parseInt(p.getProperty("language","0")),6);
  }catch(Exception e){System.err.println("TotemCounter v2: "+e);}
 }
 static void save(){
  Properties p=new Properties();
  for(int i=0;i<keys.length;i++)p.setProperty(keys[i],""+opt[i]);
  p.setProperty("selfOnly",Boolean.toString(roster.selfOnly));
  p.setProperty("hudX",""+px);p.setProperty("hudY",""+py);p.setProperty("size",""+size);
  p.setProperty("opacity",""+opacity);p.setProperty("tint",""+tint);
  p.setProperty("position",""+pos);p.setProperty("language",""+lang);
  try{Files.createDirectories(path.getParent());try(var out=Files.newOutputStream(path)){p.store(out,"TotemCounter v2");}}
  catch(Exception e){System.err.println("TotemCounter v2: "+e);}
 }
 static class_310 mc(){return class_310.method_1551();}
 public static boolean on(int i){return opt[0]&&opt[i];}
 static boolean active(){return opt[0]&&mc().field_1724!=null&&mc().field_1687!=null;}
 static Object connection;
 static boolean dead;
 static class_1799 icon;
 public static void tick(){
  var m=mc();var me=m.field_1724;
  if(connection!=m.method_1562()||me==null){
   connection=m.method_1562();fight.clear();roster.rows.clear();dead=false;stock=0;
  }
  if(!active())return;
  if(opt[1]||m.field_1755 instanceof Editor){
   roster.start(me.method_5667(),nick(me));
   for(var p:m.field_1687.method_18456()){
    if(p==me)continue;
    double dist=me.method_5858(p);
    if(dist<=4900)roster.add(p.method_5667(),nick(p),dist,p.method_5805(),p.method_7325());
   }
   roster.sort();
  }
  boolean now=me.method_29504();
  if(now&&!dead&&opt[5])fight.clear();
  dead=now;
  if(opt[7]||opt[8])stock=me.method_31548().method_18861(class_1802.field_8288);
 }
 public static boolean key(int key){
  if(mc().field_1755!=null||mc().field_1724==null)return false;
  if(key=='L'){mc().method_1507(new Settings(null));return true;}
  if(key==298&&on(1)){roster.toggle();save();return false;} // GLFW_KEY_F9
  if(key==299&&opt[0]){
   fight.clear();mc().field_1724.method_7353(class_2561.method_43470(Settings.tr(23)),true);
  }
  return false;
 }
 static String nick(class_1657 p){
  var handler=mc().method_1562();
  var entry=handler==null?null:handler.method_2871(p.method_5667());
  var display=entry==null?null:entry.method_2971();
  String text=(display==null?p.method_5476():display).getString().replaceAll("§.","").strip();
  return text.isBlank()?name(p):text;
 }
 static String name(class_1657 p){return p.method_7334().name();}
 public static void focus(class_1297 e){
  if(active()&&e instanceof class_1657 p&&p!=mc().field_1724)fight.focus(p.method_5667(),name(p));
 }
 static long time(){return System.nanoTime()/1000000L;}
 public static void damage(class_8143 packet){
  if(!active())return;
  var w=mc().field_1687;var me=mc().field_1724;
  var target=w.method_8469(packet.comp_1267());
  var source=w.method_8469(packet.comp_1269());
  if(target==me)focus(source);
  else if(target instanceof class_1657 p){
   fight.damage(p.method_5667(),source==me,time());
   if(source==me)focus(p);
  }
 }
 public static void status(class_2663 packet){
  if(!active())return;
  int s=packet.method_11470();
  if((s==35||s==3)&&packet.method_11469(mc().field_1687) instanceof class_1657 p){
   boolean self=p==mc().field_1724;
   if(s==35)fight.pop(p.method_5667(),name(p),self);
   else if(self){if(opt[5])fight.clear();}
   else fight.death(p.method_5667(),time(),opt[4]);
  }
 }
 static String arg(Object a){return a instanceof class_2561 t?t.getString():String.valueOf(a);}
 public static void message(class_2561 msg){
  if(!active())return;
  String raw=msg.getString().replaceAll("§.","").strip();
  if(opt[6]&&(raw.startsWith("Winners:")||raw.startsWith("Winner:")||raw.startsWith("Match Complete")||raw.endsWith(" has won the round.")||raw.endsWith(" has won the game!"))){fight.clear();return;}
  if(!opt[4])return;
  var me=mc().field_1724;
  if(msg.method_10851() instanceof class_2588 t&&t.method_11022().startsWith("death.")&&t.method_11023().length>=2){
   Object[] a=t.method_11023();String killer=arg(a[1]),victim=arg(a[0]);
   var handler=mc().method_1562();
   if((killer.equals(name(me))||killer.equals(me.method_5476().getString()))&&handler!=null
      &&(handler.method_2874(victim)!=null||victim.equals(fight.label))&&!victim.equals(name(me)))fight.clear();
  }
  if(fight.rival!=null){
   String v=java.util.regex.Pattern.quote(fight.label),k=java.util.regex.Pattern.quote(name(me));
   if(raw.matches("(?i)(?:You killed "+v+"|"+v+" was (?:slain|killed|blown up|shot) by "+k+"|"+k+" killed "+v+")[!.]?"))fight.clear();
  }
 }
 public static class_2561 label(class_2561 base,UUID id){
  int n=fight.count(id);if(n==0||base==null)return base;
  var out=base.method_27661();
  out.method_10852(class_2561.method_43470(opt[10]?" | ":" ").method_54663(0xaaaaaa));
  return out.method_10852(class_2561.method_43470("-"+n).method_54663(popColor(n)&0xffffff));
 }
 static int popColor(int n){return !opt[9]? -1:n<3?0xff55ff55:n<5?0xff00aa00:n<7?0xffffff55:n<9?0xffffaa00:0xffff5555;}
 static int stockColor(int n){return !opt[9]?-1:n<3?0xffff5555:n<5?0xffffaa00:n<7?0xffffff55:n<9?0xff00aa00:0xff55ff55;}
 public static void bar(class_332 g){
  if(!active()||!opt[8]||mc().field_1690.field_1842)return;
  int x=g.method_51421()/2-91,y=g.method_51443()-32;
  g.method_25294(x,y,x+182,y+5,0xff191919);
  int fill=Math.min(180,stock*10);
  if(fill>0)g.method_25294(x+1,y+1,x+1+fill,y+4,stockColor(stock));
 }
 public static void draw(class_332 g){
  if(!active()||mc().field_1690.field_1842)return;
  var me=mc().field_1724;var font=mc().field_1772;
  int w=g.method_51421(),h=g.method_51443(),own=fight.count(me.method_5667());
  int count=opt[11]?own:stock;
  if(opt[7]&&count>0){
   if(icon==null)icon=new class_1799(class_1802.field_8288);
   int x=w/2-8,y=h-38-font.field_2000-(me.field_7520>0?6:0);
   g.method_51427(icon,x,y);
   String s=(opt[11]?"-":"")+count;
   g.method_25303(font,s,Roster.textX(w,font.method_1727(s)),y+18-font.field_2000,opt[11]?popColor(count):stockColor(count));
  }
  if(opt[1]&&!(mc().field_1755 instanceof Editor)&&!(mc().field_1755 instanceof Settings))Editor.paint(g,false);
 }
}

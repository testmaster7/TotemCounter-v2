package v2;
import net.minecraft.*;
import static v2.Counter.*;
final class Editor extends class_437 {
 static final int[] hues={0xffdcc4ff,0xff9deaff,0xff97ffd4,0xffffd085,0xffffa8c2,0xffffffff};
 static final String[] help={
 "Drag to move • Scroll to resize • Right click for opacity",
 "Arrastra para mover • Rueda para tamaño • Clic der. opacidad",
 "Glisser • Molette pour la taille • Clic droit pour l’opacité",
 "Ziehen • Mausrad für Größe • Rechtsklick für Deckkraft",
 "ドラッグで移動 • ホイールでサイズ変更 • 右クリックで不透明度",
 "Перетащи • Колесо — размер • ПКМ — прозрачность"};
 static final String[] keys={
 "C  Color     R  Defaults     Esc  Save","C  Color     R  Restaurar     Esc  Guardar",
 "C  Couleur     R  Par défaut     Esc  Enregistrer","C  Farbe     R  Standard     Esc  Speichern",
 "C  色     R  初期化     Esc  保存","C  Цвет     R  Сброс     Esc  Сохранить"};
 final Settings parent;
 boolean dragging;
 double offsetX,offsetY;
 record Box(int x,int y,int w,int h){}
 Box box;
 Editor(Settings p){super(class_2561.method_43470(Settings.tr(24)));parent=p;}
 static Box paint(class_332 g,boolean editing){
  var f=mc().field_1772;
  var visible=roster.visible();
  int w=g.method_51421(),h=g.method_51443(),n=visible.size();
  if(n==0&&!editing)return new Box(0,0,0,0);
  int total=Math.max(n,1);
  float scale=size/100f;
  int per=Math.max(1,((int)(h/scale)-8)/12);
  int cols=(total+per-1)/per;
  int column=128;
  for(var row:visible)column=Math.max(column,Math.min(206,f.method_1727(row.name())+40));
  int width=column*cols,height=6+12*Math.min(per,total);
  scale=Math.min(scale,(float)w/width);
  int bw=(int)Math.ceil(width*scale),bh=(int)Math.ceil(height*scale);
  int x=Roster.position(px,w-bw),y=Roster.position(py,h-bh);
  var stack=g.method_51448();stack.pushMatrix();
  try{
   stack.translate(x,y).scale(scale);
   int hue=opt[9]?hues[tint]:-1;
   if(opacity>0){
    int a=opacity*255/100;
    g.method_25294(0,0,width,height,(a<<24)|0x151521);
    g.method_25294(0,0,width,1,(Math.min(145,a*2)<<24)|0xfafaff);
    g.method_25294(0,1,1,height,(a<<24)|0xeeeeff);
    g.method_25294(1,1,width,3,(a/3<<24)|0xdedaff);
    g.method_25294(1,height-1,width,height,(a<<24)|0x9999b0);
   }
   for(int i=0;i<total;i++){
    var row=n==0?null:visible.get(i);
    String nick=row==null?mc().method_1548().method_1676():row.name();
    int pops=row==null?0:fight.count(row.id());
    int left=i/per*column,top=4+i%per*12;
    String count=""+pops;
    int right=left+column-6-f.method_1727(count);
    g.method_25303(f,f.method_27523(nick,right-left-12),left+6,top,i==0?hue:-1);
    g.method_25303(f,count,right,top,i==0?hue:pops==0?0xffececf5:popColor(pops));
   }
  }finally{stack.popMatrix();}
  return new Box(x,y,bw,bh);
 }
 @Override public void method_25394(class_332 g,int mx,int my,float delta){
  box=paint(g,true);
  int y=box.y()<50?field_22790-40:6;
  if(!dragging){
   var stack=g.method_51448();stack.pushMatrix();
   float ratio=Math.min(1f,(field_22789-10f)/Math.max(1,field_22793.method_1727(help[lang])));
   stack.translate(field_22789/2f,y).scale(ratio);
   g.method_25300(field_22793,help[lang],0,0,-1);
   g.method_25300(field_22793,keys[lang],0,12,hues[tint]);
   g.method_25300(field_22793,"↔ "+size+"%   ◇ "+opacity+"%",0,24,-1);
   stack.popMatrix();
  }
 }
 @Override public boolean method_25402(class_11909 c,boolean twice){
  if(c.method_74245()==1){opacity=(opacity+10)%110;return true;}
  if(c.method_74245()!=0||box==null)return false;
  double x=c.comp_4798(),y=c.comp_4799();
  offsetX=x-box.x();offsetY=y-box.y();
  if(offsetX<0||offsetX>box.w()||offsetY<0||offsetY>box.h()){
   offsetX=box.w()/2.;offsetY=box.h()/2.;
  }
  dragging=true;move(c);return true;
 }
 void move(class_11909 c){
  px=Math.clamp((c.comp_4798()-offsetX)/Math.max(1,field_22789-box.w()),0,1);
  py=Math.clamp((c.comp_4799()-offsetY)/Math.max(1,field_22790-box.h()),0,1);
 }
 @Override public boolean method_25403(class_11909 c,double dx,double dy){if(dragging)move(c);return dragging;}
 @Override public boolean method_25406(class_11909 c){if(dragging)move(c);dragging=false;return true;}
 @Override public boolean method_25401(double x,double y,double dx,double dy){size=Math.clamp(size+(int)Math.signum(dy)*5,60,180);return true;}
 @Override public boolean method_25404(class_11908 k){
  switch(k.comp_4795()){
   case 67 -> tint=(tint+1)%hues.length;
   case 82 -> {px=.98;py=.5;size=100;opacity=20;tint=0;}
   case 256,257 -> method_25419();
   default -> {return super.method_25404(k);}
  }return true;
 }
 @Override public void method_25432(){save();}
 @Override public void method_25419(){save();mc().method_1507(parent);}
}

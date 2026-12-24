package v2;
import net.minecraft.*;
import static v2.Counter.*;
public class Settings extends class_437 {
 static final String[][] words={
 "Enabled|HUD • 70 blocks|Nametags|Tab list|Reset on my kill|Reset on my death|Reset on match end|Totem icon|Stock on XP bar|Colors|Separator|Icon shows pops|Top left|Top right|Middle left|Middle right|Above hotbar|ON|OFF|Reset now|Done|You|Opponent|Pops reset|Edit HUD…".split("[|]"),
 "Activado|Jugadores ≤ 70m|Nombres|Lista Tab|Al matar|Al morir|Fin en chat|Icono de tótem|Tótems en XP|Colores|Separador|Usados en icono|Arriba izq.|Arriba der.|Centro izq.|Centro der.|Sobre barra|Sí|No|Reiniciar|Listo|Tú|Rival|Contador reiniciado|Editar HUD…".split("[|]"),
 "Activé|Joueurs ≤ 70m|Noms|Liste Tab|Si je tue|Si je meurs|Fin par chat|Icône totem|Stock sur XP|Couleurs|Séparateur|Icône usages|Haut gauche|Haut droite|Milieu gauche|Milieu droite|Barre rapide|Oui|Non|Réinitialiser|Terminé|Vous|Adversaire|Compteur remis à zéro|Modifier HUD…".split("[|]"),
 "Aktiv|Spieler ≤ 70m|Namen|Tab-Liste|Bei meinem Kill|Bei meinem Tod|Chat-Spielende|Totemsymbol|Vorrat auf XP|Farben|Trenner|Verbrauch|Oben links|Oben rechts|Mitte links|Mitte rechts|Über Leiste|An|Aus|Zurücksetzen|Fertig|Du|Gegner|Zähler zurückgesetzt|HUD bearbeiten…".split("[|]"),
 "有効|半径70ブロック|名前表示|Tab リスト|自分のキル時|自分の死亡時|試合終了通知|トーテム表示|経験値バーに残数|色分け|区切り|使用数を表示|左上|右上|左中央|右中央|ホットバー上|オン|オフ|リセット|完了|自分|相手|リセットしました|HUDを編集…".split("[|]"),
 "Включено|Игроки ≤ 70м|Имена|Список Tab|Моё убийство|Моя смерть|Итог в чате|Значок|Запас на XP|Цвета|Разделитель|Расход|Слева вверху|Справа вверху|Слева в центре|Справа в центре|Над панелью|Да|Нет|Сбросить|Готово|Вы|Противник|Счётчик сброшен|Настроить HUD…".split("[|]")};
 static String tr(int n){return words[lang][n];}
 final class_437 parent;
 int top;
 public Settings(class_437 parent){super(class_2561.method_43470("TotemCounter v2"));this.parent=parent;}
 class_2561 toggle(int i){
  return class_2561.method_43470(tr(i)+"  ").method_10852(class_2561.method_43470(tr(opt[i]?17:18)).method_54663(opt[i]?0x88ff99:0xff8888));
 }
 static final String[][] hints={
  {"Clear all counts when your kill is detected.","Clear all counts when you die.","Clear all counts on a recognized match-end message, even without a kill."},
  {"Borra todo al detectar que mataste a alguien.","Borra todo cuando mueres.","Borra todo al detectar el fin de partida en el chat, incluso sin matar."},
  {"Efface les compteurs si vous tuez un joueur.","Efface les compteurs à votre mort.","Efface les compteurs à l’annonce de fin de partie, même sans élimination."},
  {"Alle Zähler bei einem eigenen Kill löschen.","Alle Zähler bei deinem Tod löschen.","Alle Zähler bei einer erkannten Spielende-Meldung löschen, auch ohne Kill."},
  {"キルを検出すると全員のカウントをリセット。","自分が死亡すると全員のカウントをリセット。","キルがなくても試合終了メッセージで全員のカウントをリセット。"},
  {"Сбросить всё, когда вы убиваете игрока.","Сбросить всё при вашей смерти.","Сбросить всё по сообщению о конце матча, даже без убийства."}
 };
 class_4185 button(int col,int row,class_2561 title,class_4185.class_4241 press){
  int width=Math.min(166,(field_22789-14)/2);
  return method_37063(class_4185.method_46430(title,press).method_46434(field_22789/2+(col==0?-width-2:2),top+row*22,width,20).method_46431());
 }
 @Override protected void method_25426(){
  top=(field_22790-224)/2+50;
  for(int j=0;j<12;j++){
   int i=j;
   var widget=button(i%2,i/2,toggle(i),b->{opt[i]=!opt[i];if(i==0)fight.clear();save();b.method_25355(toggle(i));});
   if(i>=4&&i<=6)widget.method_47400(class_7919.method_47407(class_2561.method_43470(hints[lang][i-4])));
  }
  button(0,6,class_2561.method_43470(tr(24)),b->mc().method_1507(new Editor(this)));
  button(1,6,class_2561.method_43470("文 / A    "+new String[]{"English","Español","Français","Deutsch","日本語","Русский"}[lang]),b->{lang=(lang+1)%6;save();method_37067();method_25426();});
  button(0,7,class_2561.method_43470(tr(19)+"  ["+Bindings.label(Bindings.reset)+"]"),b->{fight.clear();b.method_25355(class_2561.method_43470(tr(23)).method_54663(0x88ff99));});
  button(1,7,class_2561.method_43470(tr(20)),b->method_25419());
 }
 @Override public void method_25394(class_332 g,int x,int y,float delta){
  super.method_25394(g,x,y,delta);
  int cx=field_22789/2;
  g.method_25300(field_22793,"TotemCounter v2",cx,top-47,0xffdbc7ff);
  String nick=mc().field_1724==null?mc().method_1548().method_1676():nick(mc().field_1724);
  String score=""+(mc().field_1724==null?0:fight.count(mc().field_1724.method_5667()));
  g.method_25300(field_22793,field_22793.method_27523(nick,200)+"   "+score,cx,top-30,Editor.hues[tint]);
  String[] solo={"Only me","Solo yo","Moi seul","Nur ich","自分のみ","Только я"};
  String[] all={"Everyone","Todos","Tout le monde","Alle","全員","Все"};
  g.method_25300(field_22793,Bindings.label(Bindings.view)+"  ·  "+(roster.selfOnly?all:solo)[lang]+"     "+Bindings.label(Bindings.reset)+"  ·  "+tr(19),cx,top-16,0xffdddddd);
 }
 @Override public void method_25419(){mc().method_1507(parent);}
}

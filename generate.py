"""Generate a version-specific source tree from the Fabric 1.21.11 sources."""
import json,re,shutil,sys
from pathlib import Path
ROOT=Path(__file__).resolve().parent
versions=['1.21']+['1.21.'+str(i) for i in range(1,12)]+['26.1','26.1.1','26.1.2','26.2','26.3','26.4']
def legacy(s,b):
 if b<9:
  s=s.replace('class_304.class_11900.method_74698(class_2960.method_60655("totemcounter_v2","controls"))','"key.categories.totemcounter_v2"')
  s=s.replace('class_11909 c,boolean twice','double cx,double cy,int button').replace('class_11909 c','double cx,double cy,int button').replace('c.method_74245()','button').replace('c.comp_4798()','cx').replace('c.comp_4799()','cy').replace('move(c)','move(cx,cy,button)').replace('class_11908 k','int keyCode,int scanCode,int mods').replace('k.comp_4795()','keyCode').replace('super.method_25404(k)','super.method_25404(keyCode,scanCode,mods)')
  s=s.replace('.method_2966().id()', '.method_2966().getId()').replace('.method_7334().name()', '.method_7334().getName()')
 if b<6:
  s=s.replace('stack.pushMatrix()','stack.method_22903()').replace('stack.popMatrix()','stack.method_22909()')
  s=re.sub(r'stack.translate\((.*?)\).scale\((\w+)\);',r'stack.method_22904(\1,0);stack.method_22905(\2,\2,1);',s)
  s=s.replace('@Mixin(class_11224.class)','@Mixin(class_329.class)').replace('method_70865','method_1754').replace('tcBar(class_332 g,class_9779 t','tcBar(class_332 g,int t')
 if b<2 and 'class Names' in s:
  s=s[:s.index('@Mixin(class_897')]+'''@Mixin(class_897.class) abstract class Names {
 @ModifyVariable(method="method_3926",at=@At("HEAD"),argsOnly=true,ordinal=0)
 private class_2561 tcLabel(class_2561 label,class_1297 entity,class_2561 original,class_4587 matrices,class_4597 consumers,int light,float delta){
  return entity instanceof class_1657 && Counter.on(2)?Counter.label(label,entity.method_5667()):label;
 }
}
'''+s[s.index('@Mixin(class_355'):]
 return s
def modern(s,b):
 imports="""import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.contextualbar.*;
import net.minecraft.client.input.*;
import net.minecraft.client.multiplayer.*;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.protocol.game.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;"""
 s=s.replace('import net.minecraft.*;',imports).replace('class_4185.class_4241','Button.OnPress').replace('class_304.class_11900.method_74698','KeyMapping.Category.register')
 s=s.replace('keybinding.v1.KeyBindingHelper','keymapping.v1.KeyMappingHelper').replace('KeyBindingHelper.registerKeyBinding','KeyMappingHelper.registerKeyMapping')
 names="""304 KeyMapping 310 Minecraft 329 Gui 332 GuiGraphicsExtractor 1657 Player 1297 Entity 437 Screen 4185 Button 7919 Tooltip 11909 MouseButtonEvent 11908 KeyEvent 1799 ItemStack 1802 Items 2561 Component 2588 TranslatableContents 2960 Identifier 634 ClientPacketListener 636 MultiPlayerGameMode 2663 ClientboundEntityEventPacket 8143 ClientboundDamageEventPacket 7439 ClientboundSystemChatPacket 9779 DeltaTracker 11224 ExperienceBarRenderer 897 EntityRenderer 10017 EntityRenderState 355 PlayerTabOverlay 640 PlayerInfo""".split()
 methods="""60655 fromNamespaceAndPath 16007 getTranslatedKeyMessage 1436 consumeClick 1435 same 1415 isUnbound 1551 getInstance 1562 getConnection 1507 setScreen 7353 sendOverlayMessage 5667 getUUID 29504 isDeadOrDying 18456 players 5858 distanceToSqr 5805 isAlive 7325 isSpectator 31548 getInventory 18861 countItem 2871 getPlayerInfo 2874 getPlayerInfo 2971 getTabListDisplayName 5476 getDisplayName 7334 getGameProfile 8469 getEntity 11470 getEventId 11469 getEntity 10851 getContents 11022 getKey 11023 getArgs 27661 copy 10852 append 43470 literal 54663 withColor 51421 guiWidth 51443 guiHeight 25294 fill 51427 item 25303 text 1727 width 27523 plainSubstrByWidth 51448 pose 1548 getUser 1676 getName 25300 centeredText 25394 extractRenderState 25402 mouseClicked 74245 button 25403 mouseDragged 25406 mouseReleased 25401 mouseScrolled 25404 keyPressed 25432 removed 25419 onClose 37063 addRenderableWidget 46430 builder 46434 bounds 46431 build 25426 init 25355 setMessage 47400 setTooltip 47407 create 37067 clearWidgets 11148 handleEntityEvent 49034 handleDamageEvent 43596 handleSystemChat 2918 attack 1753 extractRenderState 70865 extractBackground 62354 extractRenderState 1918 getNameForDisplay 2966 getProfile 1574 tick""".split()
 fields='1755 screen 1724 player 1687 level 1690 options 1844 keyAdvancements 1842 hideGui 8288 TOTEM_OF_UNDYING 1772 font 2000 lineHeight 7520 experienceLevel 22789 this.width 22790 this.height 22793 font 53337 nameTag'.split()
 rec='1267 entityId 1269 sourceCauseId 763 content 4795 key 4798 x 4799 y'.split()
 mapping={prefix+'_'+k:v for prefix,a in [('class',names),('method',methods),('field',fields),('comp',rec)] for k,v in zip(a[::2],a[1::2])}
 s=re.sub(r'\b(?:class|method|field|comp)_\d+\b',lambda m:mapping[m.group()],s)
 s=s.replace("game.player.sendOverlayMessage(Component.literal(Settings.tr(23)),true)","game.player.sendOverlayMessage(Component.literal(Settings.tr(23)))")
 if b>=2:
  s=s.replace('@Mixin(Gui.class)','@Mixin(net.minecraft.client.gui.Hud.class)').replace('ExperienceBarRenderer','ExperienceBar').replace('.options.hideGui','.gui.hud.isHidden()').replace('.screen','.gui.screen()').replace('gui.gui.screen()s','gui.screens').replace('.setScreen(','.gui.setScreen(')
 if b>=4:
  s=s.replace('GuiGraphicsExtractor g,DeltaTracker t,CallbackInfo','GuiGraphicsExtractor g,CallbackInfo')
  s=re.sub(r'extractRenderState\(GuiGraphicsExtractor g,int (?:x|mx),int (?:y|my),float delta\)','extractRenderState(GuiGraphicsExtractor g)',s)
  s=s.replace('super.extractRenderState(g,x,y,delta)','super.extractRenderState(g)')
 return s
def generate(v,d):
 assert v in versions
 b=int(v.split('.')[1]) if v.startswith('26') else versions.index(v)
 modernMC=v.startswith('26')
 for f in (ROOT/'src').rglob('*.java'):
  p=d/f.relative_to(ROOT);p.parent.mkdir(exist_ok=True,parents=True)
  p.write_text((modern if modernMC else legacy)(f.read_text(encoding='utf8'),b),encoding='utf8')
 shutil.copytree(ROOT/'res',d/'res',dirs_exist_ok=True)
 p=d/'res/fabric.mod.json';meta=json.loads(p.read_text());meta['depends'].update(minecraft=v,java='>=25' if modernMC else '>=21',fabricloader='>=0.20.0' if modernMC else '>=0.18.0');p.write_text(json.dumps(meta,indent=2))
if __name__=='__main__':generate(sys.argv[1],Path(sys.argv[2]))

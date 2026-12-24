package v2.hook;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import v2.Counter;
@Mixin(class_634.class) abstract class Packets {
 @Inject(method="method_11148",at=@At("TAIL"))
 private void tcStatus(class_2663 p,CallbackInfo ci){Counter.status(p);}
 @Inject(method="method_49034",at=@At("TAIL"))
 private void tcDamage(class_8143 p,CallbackInfo ci){Counter.damage(p);}
 @Inject(method="method_43596",at=@At("TAIL"))
 private void tcMessage(class_7439 p,CallbackInfo ci){Counter.message(p.comp_763());}
}
@Mixin(class_636.class) abstract class Attack {
 @Inject(method="method_2918",at=@At("HEAD"))
 private void tcAttack(class_1657 me,class_1297 e,CallbackInfo ci){Counter.focus(e);}
}
@Mixin(class_329.class) abstract class Hud {
 @Inject(method="method_1753",at=@At("TAIL"))
 private void tcDraw(class_332 g,class_9779 t,CallbackInfo ci){Counter.draw(g);}
}
@Mixin(class_11224.class) abstract class Bar {
 @Inject(method="method_70865",at=@At("TAIL"))
 private void tcBar(class_332 g,class_9779 t,CallbackInfo ci){Counter.bar(g);}
}
@Mixin(class_897.class) abstract class Names {
 @Inject(method="method_62354",at=@At("TAIL"))
 private void tcLabel(class_1297 e,class_10017 s,float t,CallbackInfo ci){
  if(s.field_53337!=null && e instanceof class_1657 && Counter.on(2))
   s.field_53337=Counter.label(s.field_53337,e.method_5667());
 }
}
@Mixin(class_355.class) abstract class Tab {
 @Inject(method="method_1918",at=@At("RETURN"),cancellable=true)
 private void tcTab(class_640 e,CallbackInfoReturnable<class_2561> ci){
  if(Counter.on(3))ci.setReturnValue(Counter.label(ci.getReturnValue(),e.method_2966().id()));
 }
}
@Mixin(class_309.class) abstract class Keys {
 @Inject(method="method_1466",at=@At("HEAD"),cancellable=true)
 private void tcKey(long w,int action,class_11908 k,CallbackInfo ci){
  if(action==1 && (k.comp_4797()&15)==0 && Counter.key(k.comp_4795()))ci.cancel();
 }
}
@Mixin(class_310.class) abstract class Tick {
 @Inject(method="method_1574",at=@At("HEAD"))
 private void tcTick(CallbackInfo ci){Counter.tick();}
}

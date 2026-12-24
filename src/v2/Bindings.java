package v2;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.*;

public final class Bindings implements ClientModInitializer {
    static class_304 settings, view, reset;
    @Override public void onInitializeClient() {
        var category=class_304.class_11900.method_74698(class_2960.method_60655("totemcounter_v2","controls"));
        settings=KeyBindingHelper.registerKeyBinding(new class_304("key.totemcounter_v2.settings",76,category));
        view=KeyBindingHelper.registerKeyBinding(new class_304("key.totemcounter_v2.view",298,category));
        reset=KeyBindingHelper.registerKeyBinding(new class_304("key.totemcounter_v2.reset",299,category));
    }
    static String label(class_304 key) {
        return key.method_16007().getString();
    }
    private static boolean take(class_304 key) {
        boolean result=false;
        while(key.method_1436())result=true;
        return result;
    }
    static void poll(class_310 game) {
        if(settings==null)return;
        boolean open=take(settings),toggle=take(view),clear=take(reset);
        if(game.field_1755!=null||game.field_1724==null)return;
        // Older clients dispatch a shared key to just one binding.
        var advancements=game.field_1690.field_1844;
        if(!settings.method_1415() && settings.method_1435(advancements))open|=take(advancements);
        if(open){
            game.method_1507(new Settings(null));
            return;
        }
        if(toggle&&Counter.on(1)){Counter.roster.toggle();Counter.save();}
        if(clear&&Counter.on(0)){
            Counter.fight.clear();
            game.field_1724.method_7353(class_2561.method_43470(Settings.tr(23)),true);
        }
    }
}

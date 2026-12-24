package v2;
import com.terraformersmc.modmenu.api.*;
public class Menu implements ModMenuApi {
 public ConfigScreenFactory<?> getModConfigScreenFactory(){return Settings::new;}
}

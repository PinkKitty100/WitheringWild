package witheringwild;

import static mindustry.Vars.*;

import arc.*;
import mindustry.mod.*;
import witheringwild.content.*;

public class WWMod extends Mod {

    @Override
    public void loadContent() {
        WWPlanets.load();
        WWSectorPresets.load();
        
        WWAttributes.load();
        WWItems.load();
        WWUnitTypes.load();
        WWBlocks.load();

        WWTechTree.load();
    }

    

    @Override
    public void init() {
        var ww = mods.locateMod("withering-wild").meta;
        ww.displayName = Core.bundle.get("mod.withering-wild.name");
        ww.author = Core.bundle.get("mod.withering-wild.author");
        ww.description = Core.bundle.get("mod.withering-wild.description");
        ww.subtitle = Core.bundle.get("mod.withering-wild.subtitle-" + (short)(Math.floor(Math.random()*5)+1));
    }
}
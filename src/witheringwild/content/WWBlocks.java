package witheringwild.content;

import witheringwild.graphics.WWPal;
import witheringwild.world.blocks.production.*;
import witheringwild.world.draw.*;

import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.draw.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.storage.*;

import static mindustry.type.ItemStack.*;

public class WWBlocks {
    public static Block

    // environment
    tree,

    // boulders

    // ores
    
    // wall ores

    // crafting

    // sandbox

    // walls

    // defense

    // transport

    // fluids

    // power

    // production

    grassCutter, harvester, treeCutter,

    // storage

    coreRoot,

    // turrets

    chills

    // units

    // payloads

    // logic
    
    // campaign only


    ;

    public static void load() {
        
        Blocks.grass.attributes.set(WWAttributes.organicProduction, 1);
        Blocks.sand.playerUnmineable = false;

        tree = new ResourceCreator("tree") {{
            requirements(Category.production, with(WWItems.wood, 25));
            outputItem = new ItemStack(WWItems.wood, 2);
            craftTime = 8*60f;
            itemCapacity = 2;
            hasItems = true;
            hasLiquids = hasPower = false;
            drawer = new DrawTree();
            clipSize = 90f;
        }};

        grassCutter = new AttributeCrafter("grass-cutter") {{
            requirements(Category.production, with(Items.sand, 10));
            outputItem = new ItemStack(WWItems.weed, 2);
            craftTime = 300f;
            itemCapacity = 50;
            hasItems = true;
            hasLiquids = false;
            hasPower = false;

            attribute = WWAttributes.organicProduction;
            baseEfficiency = 0f;
            minEfficiency = 0.001f;
            boostScale = 0.25f;

            size = 2;
            fillsTile = false;
            drawer = new DrawMulti(
                new DrawRegion(),
                new DrawRegion("-rotator", 3.5f, true),
                new DrawRegion("-top")
            );
        }};

        harvester = new Drill("harvester") {{
            requirements(Category.production, with(Items.sand, 10, WWItems.weed, 2));
            tier = 1;
            drillTime = 250;
            size = 1;
            researchCostMultiplier = 0.05f;
          
            consumeLiquid(Liquids.water, 0.5f / 60f).boost();
        }};
 
        treeCutter = new ResourceCatalyst("tree-cutter") {{
            requirements(Category.production, with(Items.sand, 50, WWItems.weed, 10));
            size = 2;
            range = 30;

            condition = (b -> b.block.name.endsWith("tree"));
        }};

        coreRoot = new CoreBlock("core-root") {{
            requirements(Category.effect, with(), true);
            isFirstTier = true;

            size = 1;
            health = 600;
            itemCapacity = 2000;
            
            unitCapModifier = 5;
            
            unitType = WWUnitTypes.one;
        }};

        chills = new ItemTurret("chills") {{
            requirements(Category.turret, with(Items.sand, 10));
            
            ammo(
                Items.sand, new BasicBulletType(5f, 2) {{
                    width = 2f;
                    height = 2f;
                    ammoMultiplier = 3;
                    lifetime = 5.5f;

                    knockback = 1;

                    hitEffect = Fx.hitSquaresColor;
                    despawnEffect = Fx.despawn;
                    hitColor = backColor = WWPal.sand.bulletBack;
                    frontColor = WWPal.sand.bulletFront;
                }}
            );

            shoot = new ShootSpread(10, 9f);

            reload = 30f;
            range = 30;
            shootCone = 40f;
            health = 250;
            inaccuracy = 6.5f;

            drawer = new DrawTurret() {{
                parts.addAll(
                    new RegionPart("-mid"),
                    new RegionPart("-blade") {{
                        progress = PartProgress.warmup;
                        rotation = 45f;
                        moveRot = -45f;
                        moveX = 0f;
                        moveY = 2.5f;
                        mirror = true;
                    }}
                );
            }};
            shootEffect = Fx.shootSmokeSquareBig;

            coolant = consumeCoolant(0.3f);
            researchCostMultiplier = 0.1f;
        }};
    }
}
package witheringwild.content;

import arc.struct.Seq;
import mindustry.*;
import mindustry.ai.*;
import mindustry.ai.types.*;
import mindustry.content.*;
import mindustry.entities.abilities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import witheringwild.graphics.*;

public class WWUnitTypes {
    public static UnitType 
        // core
            one,

        // ground
            snake,

        // support
            ladybug

        // naval


        ;

    public static void load() {
        one = new UnitType("one") {{

            health = 160;

            flying = true;
            speed = 3.5f;
            drag = 0.05f;
            accel = 0.1f;
            rotateSpeed = 20;
            strafePenalty = 0.9f;

            mineTier = 1; // Maybe more ? Depends on what ores will be added.
            mineSpeed = 1.5f;
            buildSpeed = 0.75f;
            payloadCapacity = 0;
            fogRadius = 0;
            aiController = BuilderAI::new;

            hitSize = 4;
            coreUnitDock = true;
            crashDamageMultiplier = 0;
            allowedInPayloads = false;
            isEnemy = false;

            buildBeamOffset = 3.8f;
            engineOffset = 4;
            engineSize = 1.2f;


            weapons.add(
                new Weapon("one-weapon") {{
                    bullet = new BasicBulletType(2.5f, 4) {{
                        width = 7;
                        height = 9;
                        lifetime = 1 * 60f;
                        buildingDamageMultiplier = 0;
                        hittable = false;
                    }};
                    
                    reload = 5;
                    recoil = 0;
                    x = 0;
                    shootY = -2;
                    shootCone = 180;

                    mirror = false;
                    useAmmo = false;
                    showStatSprite = false;
                }}
            );
            constructor = UnitEntity::create;
        }};

        snake = new UnitType("snake"){{
            health = 500;
            armor = 2;
            hitSize = 9f;
            omniMovement = false;
            rotateSpeed = 2.5f;
            drownTimeMultiplier = 0.3f;
            segments = 3;
            drawBody = false;
            crushDamage = 0.5f;
            aiController = HugAI::new;
            constructor = CrawlUnit::create;
            targetAir = false;

            weapons.add(
                new Weapon("snake-weapon") {{
                    reload = 60f;
                    mirror = false;
                    bullet = new BasicBulletType();
                }}
            );

            segmentScl = 3f;
            segmentPhase = 5f;
            segmentMag = 0.5f;
            speed = 1.2f;
        }};

        ladybug = new UnitType("ladybug") {{

            constructor = LegsUnit::create;
            aiController = SuicideAI::new;

            speed = 0.72f;
            drag = 0.11f;
            hitSize = 5f;
            rotateSpeed = 10f;
            health = 200;
            armor = 4f;
            stepShake = 0f;

            legCount = 6;
            legGroupSize = 3;
            legLength = 6f;
            legSpeed = 0.1f;
            legForwardScl = 0.6f;
            legBaseOffset = 0f;
            legMoveSpace = 1.4f;
            legExtension = -1f;
            legLengthScl = 0.8f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legStraightness = 0f;
            lockLegBase = true;
            legContinuousMove = true;
            hovering = true;
            legPhysicsLayer = false;
            rippleScale = 0.2f;
            allowLegStep = false; // see init() Override below

            shadowElevation = 0.1f;
            groundLayer = Layer.legUnit - 1f;
            targetAir = false;
            researchCostMultiplier = 0f;

            parts.addAll(
                new HaloPart() {{
                    progress = PartProgress.warmup.compress(0.18f, 0.4f);
                    triLengthTo = 3f;
                }},
                new HaloPart() {{
                    progress = PartProgress.warmup.compress(0.36f, 0.6f);
                    triLengthTo = 3f;
                    haloRotation = 60f;
                    mirror = true;
                }},
                new HaloPart() {{
                    progress = PartProgress.warmup.compress(0.54f, 0.75f);
                    triLengthTo = 3f;
                    haloRotation = 120f;
                    mirror = true;
                }},
                new HaloPart() {{
                    progress = PartProgress.warmup.compress(0.72f, 0.9f);
                    triLengthTo = 3f;
                    haloRotation = 180f;
                }}
            );

            Seq<DrawPart> newParts = new Seq<>();
            parts.forEach(part -> {
                HaloPart p = (HaloPart) part;
                newParts.add(new HaloPart() {{
                    progress = p.progress;
                    shapes = p.shapes;
                    haloRotation = p.haloRotation;
                    mirror = p.mirror;
                    triLengthTo = 1.5f;
                    shapeRotation = 180f;
                }});
            });
            parts.addAll(newParts);

            parts.forEach(part -> {
                HaloPart p = (HaloPart) part;
                p.progress = p.progress.absin(5, 0.2f).add(-0.2f);
                p.clampProgress = true;
                p.tri = true;
                p.shapes = 1;
                p.sides = 3;
                p.layer = Layer.effect;
                p.radius = 0f;
                p.radiusTo = 3f;
                p.triLength = 0f;
                p.haloRadius = 2f;
                p.haloRadiusTo = 5f;
                p.color = Pal.accent;
                p.colorTo = Pal.heal;
            });

            weapons.add(
                new Weapon(){{
                    shoot = new ShootPattern();

                    shootWarmupSpeed = 1 / 150f;
                    linearWarmup = true;
                    minWarmup = 1;

                    reload = 60f;
                    shootCone = 180f;
                    shootOnDeath = true;
                    targetUnderBlocks = false;

                    ejectEffect = Fx.none;
                    shootSound = Sounds.explosion;
                    
                    x = y = shootX = shootY = 0f;
                    mirror = false;

                    bullet = new MultiBulletType(
                        new EmptyBulletType() {{
                            damage = 8;
                            splashDamage = 8;
                            splashDamageRadius = 5f * Vars.tilesize;
                            instantDisappear = true;
                            hitSound = Sounds.explosion;
                            fragBullets = 6;
                            fragBullet = new LaserBoltBulletType(1.5f, 8) {{
                                healAmount = 10f;
                                lifetime = 30f;
                                backColor = WWPal.grass.bulletBack;
                                frontColor = WWPal.grass.bulletFront;
                            }};
                            rangeOverride = 5f * Vars.tilesize;
                            killShooter = true;
                            fragSpread = 60f;
                            fragRandomSpread = fragOffsetMin = fragOffsetMax = 0f;
                            fragVelocityMin = 1f;
                        }},
                        new EmptyBulletType() {{
                            damage = 10;
                            instantDisappear = true;
                            hitSound = Sounds.explosion;
                            fragBullets = 12;
                            fragBullet = new LaserBoltBulletType(2f, 8) {{
                                healAmount = 5f;
                                lifetime = 20f;
                                backColor = WWPal.grass.bulletBack;
                                frontColor = WWPal.grass.bulletFront;
                            }};
                            fragSpread = 30f;
                            fragRandomSpread = fragOffsetMin = fragOffsetMax = 0f;
                            fragVelocityMin = 1f;
                        }}
                    );
                }}
            );

            abilities.add(new SpawnDeathAbility(new UnitType("ladybug-buff") {{
                constructor = TimedKillUnit::create;
                lifetime = 1f;
                hidden = true;
                hoverable = drawBody = drawSoftShadow = drawShields = drawCell = drawMinimap = false;
                abilities.add(
                    new EnergyFieldAbility(10f, 1f, 5f * Vars.tilesize) {{
                        healPercent = 5f;
                        maxTargets = 80;
                    }},
                    new ShieldRegenFieldAbility(15, 50, 1f, 5f * Vars.tilesize) 
                );
            }}, 1,0) {{
                hidden = true;
            }});
            
        }
        @Override
        public void init() {
            // yeah, it looks that all this stuff is required just because of default settings...
            super.init();
            allowLegStep = false;
            flowfieldPathType = Pathfinder.costGround;
            pathCost = ControlPathfinder.costGround;
            pathCostId = ControlPathfinder.costTypes.indexOf(pathCost);
            if(pathCostId == -1) pathCostId = 0;
            sample = constructor.get();
        }};
    }
}

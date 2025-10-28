package witheringwild.graphics;

import arc.graphics.*;

public class ColorPack {
    
    public Color light, medium, dark, bulletFront, bulletBack;

    public ColorPack() {
    }
    public ColorPack(Color c) {
        set(c,c,c,c,c);
    }
    public ColorPack(Color light, Color medium, Color dark) {
        set(light, medium, dark, light, medium);
    }
    public ColorPack(Color light, Color medium, Color dark, Color bulletFront, Color bulletBack) {
        set(light, medium, dark, bulletFront, bulletBack);
    }
    public ColorPack(ColorPack c) {
        set(c);
    }

    public ColorPack set(Color light, Color medium, Color dark, Color bulletFront, Color bulletBack) {
        this.light = light;
        this.medium = medium;
        this.dark = dark;
        this.bulletFront = bulletFront;
        this.bulletBack = bulletBack;
        return this;
    }
    public ColorPack set(ColorPack c) {
        this.light = c.light;
        this.medium = c.medium;
        this.dark = c.dark;
        this.bulletFront = c.bulletFront;
        this.bulletBack = c.bulletBack;
        return this;
    }

    public ColorPack light(Color light) {
        this.light = light;
        return this;
    }
    public ColorPack medium(Color medium) {
        this.medium = medium;
        return this;
    }
    public ColorPack dark(Color dark) {
        this.dark = dark;
        return this;
    }
    public ColorPack bulletFront(Color bulletFront) {
        this.bulletFront = bulletFront;
        return this;
    }
    public ColorPack bulletBack(Color bulletBack) {
        this.bulletBack = bulletBack;
        return this;
    }

    public ColorPack copy() {
        return new ColorPack(this);
    }
    public ColorPack deepCopy() {
        return new ColorPack(light.cpy(), medium.cpy(), dark.cpy(), bulletFront.cpy(), bulletBack.cpy());
    }

}
